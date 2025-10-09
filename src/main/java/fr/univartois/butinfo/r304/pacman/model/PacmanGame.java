package fr.univartois.butinfo.r304.pacman.model;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.model.map.MapGenerator;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.model.animated.Fantomes;
import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;
import javafx.animation.AnimationTimer;
public final class PacmanGame {
   public static final Random RANDOM = new Random();
   public static final int DEFAULT_SPEED = 150;
   private final int width;
   private final int height;
   private final ISpriteStore spriteStore;
   private GameMap gameMap;
   private Pacman player;
   private int nbGhosts;
   private int nbGums;
   private final List<IAnimated> movingObjects = new CopyOnWriteArrayList<>();
   private final List<IAnimated> animatedObjects = new CopyOnWriteArrayList<>();
   private final AnimationTimer animation = new GameAnimation(movingObjects, animatedObjects);
   private IPacmanController controller;
   public PacmanGame(int gameWidth, int gameHeight, ISpriteStore spriteStore, int nbGhosts) {
       this.width = gameWidth;
       this.height = gameHeight;
       this.spriteStore = spriteStore;
       this.nbGhosts = nbGhosts;
   }
   public void setController(IPacmanController controller) { this.controller = controller; }
   public ISpriteStore getSpriteStore() { return spriteStore; }
   public int getWidth() { return width; }
   public int getHeight() { return height; }
   public void prepare() {
       gameMap = createMap();
       controller.prepare(gameMap);
   }
   private GameMap createMap() { // Génère la grille du labyrinthe en se basant sur les cellules calculé selon la taille de l'écran
       int cellSize = spriteStore.getSpriteSize();
       int cellsWidth = width / cellSize;
       int cellsHeight = height / cellSize;
       MapGenerator generator = new MapGenerator(spriteStore);
       GameMap map = generator.generateMap(cellsHeight, cellsWidth);
       nbGums = map.getEmptyCells().size(); // stock le nombre total de pac-gommes
       return map;
   }
   public void start() { // Demarre une partie , prépare la carte , crée les objets animés
       prepare();
       createAnimated();
       initStatistics();
       animation.start();
   }
   private void createAnimated() {
       clearAnimated();
       // Player
       Sprite pacmanSprite = spriteStore.getSprite("pacman/half-open");//Génère l'image (sprite) du pacman
       player = new Pacman(this, 0, 0, pacmanSprite, 3); //Le pacman possède 3 points de vies
       animatedObjects.add(player); //ajoute le pacman à la liste des objets animés
       spawnAnimated(player); // fait apparaître le joueur sur la carte
       // Ghosts
       String[] color = {"orange","blue","red","pink"};
       String ghostcolor = color[PacmanGame.RANDOM.nextInt(color.length)];
       Sprite ghostSprite = spriteStore.getSprite("ghosts/" + ghostcolor + "/1");
       for (int i = 0; i < nbGhosts; i++) {
           Fantomes ghost = new Fantomes(this, 0, 0, ghostSprite, null);
           ghost.setHorizontalSpeed(DEFAULT_SPEED * 0.8);
           animatedObjects.add(ghost);
           spawnAnimated(ghost);
       }
       // Pac-gommes
       Sprite gumSprite = spriteStore.getSprite("pacgum");
       List<Cell> emptyCells = gameMap.getEmptyCells();
       nbGums = emptyCells.size();
       for (Cell cell : emptyCells) {
           PacGommes gum = new PacGommes(
               this,
               cell.getColumn() * spriteStore.getSpriteSize(),
               cell.getRow() * spriteStore.getSpriteSize(),
               gumSprite
           );
           addAnimated(gum);
       }
   }
   private void initStatistics() {
       controller.bindLife(player.getLives());
       controller.bindScore(player.getScore());
   }
   private void spawnAnimated(IAnimated animated) {
       List<Cell> spawnableCells = gameMap.getEmptyCells();
       if (!spawnableCells.isEmpty()) {
           Cell cell = spawnableCells.get(RANDOM.nextInt(spawnableCells.size()));
           animated.setX(cell.getColumn() * spriteStore.getSpriteSize());
           animated.setY(cell.getRow() * spriteStore.getSpriteSize());
           addMoving(animated);
       }
   }
   public void moveUp() { stopMoving(); player.setVerticalSpeed(-DEFAULT_SPEED); }
   public void moveRight() { stopMoving(); player.setHorizontalSpeed(DEFAULT_SPEED); }
   public void moveDown() { stopMoving(); player.setVerticalSpeed(DEFAULT_SPEED); }
   public void moveLeft() { stopMoving(); player.setHorizontalSpeed(-DEFAULT_SPEED); }
   public void stopMoving() {
       player.setVerticalSpeed(0);
       player.setHorizontalSpeed(0);
   }
   public Cell getCellAt(int x, int y) {
       int row = y / spriteStore.getSpriteSize();
       int column = x / spriteStore.getSpriteSize();
       return gameMap.getAt(row, column);
   }
   public void addMoving(IAnimated object) {
       movingObjects.add(object);
       addAnimated(object);
   }
   public void addAnimated(IAnimated object) {
       animatedObjects.add(object);
       controller.addAnimated(object);
       object.onSpawn();
   }
   public void removeAnimated(IAnimated object) {
       animatedObjects.remove(object);
       object.onDespawn();
       object.onDestruction();
   }
   private void clearAnimated() {
       for (IAnimated animated : animatedObjects) {
           animated.onDespawn();
           animated.onDestruction();
       }
       animatedObjects.clear();
   }
   public void pacGumEaten(IAnimated gum) {
       nbGums--;
       removeAnimated(gum);
       if (nbGums <= 0) gameOver("YOU WIN!");
   }
   public void playerIsDead() { gameOver("YOU HAVE BEEN KILLED!"); }
   private void gameOver(String message) {
       animation.stop();
       controller.gameOver(message);
   }
}
