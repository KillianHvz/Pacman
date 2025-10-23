package fr.univartois.butinfo.r304.pacman.model;
import java.util.List;

import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.model.map.ILabyrinthe;
import fr.univartois.butinfo.r304.pacman.model.map.MapGenerator;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.model.animated.Fantomes;
import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;
import javafx.animation.AnimationTimer;
/**
 * Classe représentant le jeu Pac-Man.
 * Elle gère la carte, les personnages, les pac-gommes et l'animation du jeu.
 * Utilise le patron Strategy pour le générateur de labyrinthe.
 * 
 * @version 0.2.0
 */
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
   private ILabyrinthe mapGenerator;
   /**
    * Constructeur du jeu Pac-Man.
    * 
    * @param gameWidth Largeur de la fenêtre de jeu en pixels
    * @param gameHeight Hauteur de la fenêtre de jeu en pixels
    * @param spriteStore Magasin de sprites utilisé pour l'affichage
    * @param nbGhosts Nombre de fantômes dans la partie
    */
   public PacmanGame(int gameWidth, int gameHeight, ISpriteStore spriteStore, int nbGhosts) {
       this.width = gameWidth;
       this.height = gameHeight;
       this.spriteStore = spriteStore;
       this.nbGhosts = nbGhosts;
   }
   /**
    * Définit le contrôleur du jeu.
    * 
    * @param controller Contrôleur Pac-Man
    */
   public void setController(IPacmanController controller) { this.controller = controller; }
   /** @return Le magasin de sprites utilisé par le jeu */
   public ISpriteStore getSpriteStore() { return spriteStore; }
   /** @return Largeur du jeu en pixels */
   public int getWidth() { return width; }
   /** @return Hauteur du jeu en pixels */
   public int getHeight() { return height; }
   /**
    * Prépare la partie en générant la carte et en initialisant le contrôleur.
    */
   public void prepare() {
       gameMap = createMap();
       controller.prepare(gameMap);
   }
   /**
    * Définit le générateur de labyrinthe à utiliser pour la génération de la carte.
    * 
    * @param mapGenerator Générateur de labyrinthe implémentant ILabyrinthe
    */
   public void setMapGenerator(ILabyrinthe mapgenerator) {
       this.mapGenerator = mapgenerator;
   }
   /**
    * Génère la carte du jeu en fonction de la taille de la fenêtre et du générateur choisi.
    * Si aucun générateur n'est défini, utilise MapGenerator par défaut.
    * 
    * @return La carte générée
    */
   private GameMap createMap() { // Génère la grille du labyrinthe en se basant sur les cellules calculé selon la taille de l'écran
       int cellSize = spriteStore.getSpriteSize();
       int cellsWidth = width / cellSize;
       int cellsHeight = height / cellSize;
       if(mapGenerator == null) {
           mapGenerator = new MapGenerator(spriteStore);
       }
       GameMap map = mapGenerator.generateMap(cellsHeight, cellsWidth);
       nbGums = map.getEmptyCells().size(); // stock le nombre total de pac-gommes
       return map;
   }
   
   public void start() { // Start a game, prepare the map, create animated objects
       prepare();
       createAnimated();
       initStatistics();
       animation.start();
   }
   /**
    * Crée et place tous les objets animés : Pac-Man, fantômes et pac-gommes.
    */
   private void createAnimated() {
       clearAnimated();
       int cellSize = spriteStore.getSpriteSize();

       // Player
       Sprite pacmanSprite = spriteStore.getSprite("pacman/half-open");//Génère l'image (sprite) du pacman
       pacmanSprite.setWidth((int)(cellSize * 0.8));
       pacmanSprite.setHeight((int)(cellSize * 0.8));
       player = new Pacman(this, 0, 0, pacmanSprite, 3); //Le pacman possède 3 points de vies
       animatedObjects.add(player); //ajoute le pacman à la liste des objets animés
       spawnAnimated(player); // fait apparaître le joueur sur la carte
       // Ghosts
       String[] color = {"orange","blue","red","pink"};
       for (int i = 0; i < nbGhosts; i++) {
           Sprite ghostSprite = spriteStore.getSprite("ghosts/" + color[i % nbGhosts] + "/1"); // fait une couleur différentes pour chaque fantômes
           ghostSprite.setWidth((int)(cellSize * 0.8));
           ghostSprite.setHeight((int)(cellSize * 0.8));
           Fantomes ghost = new Fantomes(this, 0, 0, ghostSprite, null);
           ghost.setHorizontalSpeed(DEFAULT_SPEED * 0.8);
           animatedObjects.add(ghost);
           spawnAnimated(ghost); // Place le fantôme sur la carte 
       }
       // Pac-gommes
       Sprite gumSprite = spriteStore.getSprite("pacgum");
       List<Cell> emptyCells = gameMap.getEmptyCells();
       nbGums = emptyCells.size(); // Total des pac-gommes
       for (Cell cell : emptyCells) {
           PacGommes gum = new PacGommes(
               this,
               cell.getColumn() * spriteStore.getSpriteSize(),
               cell.getRow() * spriteStore.getSpriteSize(),
               gumSprite
           );
           addAnimated(gum);// Ajoute les pac-gommes à la carte
       }
   }
   /**
    * les statistiques du joueur sont liées à l’interface graphique.
    */
   private void initStatistics() {
       controller.bindLife(player.getLives());
       controller.bindScore(player.getScore());
   }
   /**
    * Place un objet animé à un endroit aléatoire de la carte.
    */
   private void spawnAnimated(IAnimated animated) {
       List<Cell> spawnableCells = gameMap.getEmptyCells();
       if (!spawnableCells.isEmpty()) {
           Cell cell = spawnableCells.get(RANDOM.nextInt(spawnableCells.size()));
           animated.setX(cell.getColumn() * spriteStore.getSpriteSize());
           animated.setY(cell.getRow() * spriteStore.getSpriteSize());
           addMoving(animated);
       }
   }
   /**
    * Déplacement du joueur
    */
   public void moveUp() { stopMoving(); player.setVerticalSpeed(-DEFAULT_SPEED); }
   public void moveRight() { stopMoving(); player.setHorizontalSpeed(DEFAULT_SPEED); }
   public void moveDown() { stopMoving(); player.setVerticalSpeed(DEFAULT_SPEED); }
   public void moveLeft() { stopMoving(); player.setHorizontalSpeed(-DEFAULT_SPEED); }
   public void stopMoving() {
       player.setVerticalSpeed(0);
       player.setHorizontalSpeed(0);
   }
   /**
    * Renvoie la cellule correspondant aux coordonnées à l'écran.
    */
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
   /**
    * Supprime tous les objets animés du jeu.
    */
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
       if (nbGums <= 0) gameOver("YOU WIN!"); // Tous les pac-gommes sont mangés
   }
   public void playerIsDead() { gameOver("YOU HAVE BEEN KILLED!"); } // Le joueur meurt 
   private void gameOver(String message) {
       animation.stop();
       controller.gameOver(message);
   }
}
