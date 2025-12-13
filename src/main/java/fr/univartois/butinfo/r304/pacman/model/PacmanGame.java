package fr.univartois.butinfo.r304.pacman.model;

import java.util.List;

import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

import fr.univartois.butinfo.r304.pacman.model.map.*;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.model.animated.*;
import fr.univartois.butinfo.r304.pacman.model.bonus.Bonus;
import javafx.animation.AnimationTimer;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.util.Duration;

/**
 * Classe représentant le jeu Pac-Man.
 * Gère la carte, les personnages et l'animation du jeu.
 *
 * @author
 */
public final class PacmanGame {
	public static final Random RANDOM = new Random();
    public static final int DEFAULT_SPEED = 60;

    /**
     * Probabilité qu’une pac-gomme soit une méga-gomme.
     * Ici : 10 % des gommes seront des méga-gommes.
     */
    private static final double MEGA_GUM_PROBABILITY = 0.10;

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
    private LevelManager levelManager;
    private GameElementFactory levelFactory;

    public PacmanGame(int gameWidth, int gameHeight, ISpriteStore spriteStore, int nbGhosts, LevelManager levelManager) {
        this.width = gameWidth;
        this.height = gameHeight;
        this.spriteStore = spriteStore;
        this.nbGhosts = nbGhosts;
        this.levelManager = levelManager;
        this.levelFactory = levelManager.getFactoryLevel(1);
    }

    public void setController(IPacmanController controller) {
        this.controller = controller;
    }

    public ISpriteStore getSpriteStore() {
        return spriteStore;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void prepare() {
        gameMap = createMap();
        controller.prepare(gameMap);
    }

    public void setMapGenerator(ILabyrinthe mapgenerator) {
        this.mapGenerator = mapgenerator;
    }

    public List<IAnimated> getAnimatedObjects() {
        return animatedObjects;
    }

    public GameMap getGameMap() {
        return gameMap;
    }

    private GameMap createMap() {
        int cellSize = spriteStore.getSpriteSize();
        int cellsWidth = width / cellSize;
        int cellsHeight = height / cellSize;

        // Choix aléatoire d’un générateur
        int choice = RANDOM.nextInt(3); // 0, 1 ou 2
        switch (choice) {
            case 0 -> mapGenerator = new MapGenerator(spriteStore);           // labyrinthe classique
            case 1 -> mapGenerator = new SimpleBorderMapGenerator(spriteStore); // bordures seulement
            case 2 -> mapGenerator = new ClassicMapGenerator(spriteStore);   // génération aléatoire
            default -> mapGenerator = new MapGenerator(spriteStore);
        } // TODO, à changer une fois les classes EasyLevelFactory et HardLevelFactory complétées

        GameMap map = mapGenerator.generateMap(cellsHeight, cellsWidth);
        nbGums = map.getEmptyCells().size();
        return map;
    }

    public void start() {
        prepare();
        createAnimated();
        initStatistics();
        animation.start();
    }

    private void createAnimated() {
        clearAnimated();
        int cellSize = spriteStore.getSpriteSize();

        // Création du joueur
        Sprite pacmanSprite = spriteStore.getSprite("pacman/half-open");
        pacmanSprite.setWidth((int) (cellSize * 0.6));
        pacmanSprite.setHeight((int) (cellSize * 0.6));
        player = new Pacman(this, 0, 0, pacmanSprite, 3);
        animatedObjects.add(player);
        spawnAnimated(player);

        // Création des fantômes
        String[] colors = {"orange", "blue", "red", "pink"};
        for (int i = 0; i < nbGhosts; i++) {
            Sprite ghostSprite = spriteStore.getSprite("ghosts/" + colors[i % nbGhosts] + "/1");
            ghostSprite.setWidth((int) (cellSize * 0.8));
            ghostSprite.setHeight((int) (cellSize * 0.8));

            Fantomes ghost = new Fantomes(
                    this,
                    0,
                    0,
                    ghostSprite,
                    Fantomes.Couleurs.values()[i % Fantomes.Couleurs.values().length]
            );

            // Comportement selon le type de carte
            if (mapGenerator instanceof SimpleBorderMapGenerator) {
                // carte simple : déplacement lent et aléatoire
                ghost.setBaseSpeed(100.0);
                ghost.setMoveStrategy(new RandomGhostMoveStrategy());
            } else if (mapGenerator instanceof ClassicMapGenerator) {
                // carte très ouverte : fantômes rapides et agressifs
                ghost.setBaseSpeed(250.0);
                if (ghost.getCouleur() == Fantomes.Couleurs.ROUGE)
                    ghost.setMoveStrategy(new ChasingGhostMoveStrategy());
                else if (ghost.getCouleur() == Fantomes.Couleurs.ORANGE)
                    ghost.setMoveStrategy(new FleeingGhostMoveStrategy());
                else
                    ghost.setMoveStrategy(new RandomGhostMoveStrategy());
            } else if (mapGenerator instanceof MapGenerator) {
                // carte classique : équilibre
                ghost.setBaseSpeed(180.0);
                if (ghost.getCouleur() == Fantomes.Couleurs.ROUGE)
                    ghost.setMoveStrategy(new ChasingGhostMoveStrategy());
                else if (ghost.getCouleur() == Fantomes.Couleurs.ORANGE)
                    ghost.setMoveStrategy(new FleeingGhostMoveStrategy());
                else
                    ghost.setMoveStrategy(new RandomGhostMoveStrategy());
            }

            animatedObjects.add(ghost);
            spawnAnimated(ghost);
        }

        // Pac-gommes + méga-gommes
        Sprite gumSprite = spriteStore.getSprite("pacgum");
        // Pour l’instant on réutilise le même sprite pour la méga-gomme.
        // Tu pourras mettre un sprite différent si tu en as un.
        Sprite megaGumSprite = spriteStore.getSprite("megagum");
        megaGumSprite.setWidth((int)(cellSize * 0.9));
        megaGumSprite.setHeight((int)(cellSize * 0.9));

        List<Cell> emptyCells = gameMap.getEmptyCells();
        nbGums = emptyCells.size();

        for (Cell cell : emptyCells) {
            double x = cell.getColumn() * spriteStore.getSpriteSize();
            double y = cell.getRow() * spriteStore.getSpriteSize();

            if (RANDOM.nextDouble() < MEGA_GUM_PROBABILITY) {
                // Méga-gomme
                MegaPacGum mega = new MegaPacGum(
                        this,
                        x,
                        y,
                        megaGumSprite
                );
                addAnimated(mega);
            } else {
                // Pac-gomme classique
                PacGommes gum = new PacGommes(
                        this,
                        x,
                        y,
                        gumSprite
                );
                addAnimated(gum);
            }
        }

        // Ajout de bonus variés sur la carte
        for (int i = 0; i < 5; i++) { // Par exemple, 5 bonus
            List<Cell> empty = gameMap.getEmptyCells();
            if (empty.isEmpty()) break;
            Cell cell = empty.get(RANDOM.nextInt(empty.size()));
            double x = cell.getColumn() * spriteStore.getSpriteSize();
            double y = cell.getRow() * spriteStore.getSpriteSize();
            fr.univartois.butinfo.r304.pacman.model.bonus.IBonus bonus = fr.univartois.butinfo.r304.pacman.model.bonus.BonusFactory.createRandomBonus(this, x, y);
            addAnimated((fr.univartois.butinfo.r304.pacman.model.IAnimated) bonus);
        }

        // Ajout de tous les bonus présents dans les ressources
        String[] bonusSprites = {"cherries", "apple", "melon", "bell", "key", "galaxian", "orange", "strawberry"};
        for (String spriteName : bonusSprites) {
            List<Cell> empty = gameMap.getEmptyCells();
            if (empty.isEmpty()) break;
            Cell cell = empty.get(RANDOM.nextInt(empty.size()));
            double x = cell.getColumn() * spriteStore.getSpriteSize();
            double y = cell.getRow() * spriteStore.getSpriteSize();
            Sprite sprite = spriteStore.getSprite(spriteName);
            fr.univartois.butinfo.r304.pacman.model.bonus.Bonus bonus = new fr.univartois.butinfo.r304.pacman.model.bonus.Bonus(this, x, y, sprite);
            addAnimated(bonus);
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

    public void moveUp() {
        stopMoving();
        player.setVerticalSpeed(-DEFAULT_SPEED);
        player.setRotate(270);
    }

    public void moveRight() {
        stopMoving();
        player.setHorizontalSpeed(DEFAULT_SPEED);
        player.setRotate(0);
    }

    public void moveDown() {
        stopMoving();
        player.setVerticalSpeed(DEFAULT_SPEED);
        player.setRotate(90);
    }

    public void moveLeft() {
        stopMoving();
        player.setHorizontalSpeed(-DEFAULT_SPEED);
        player.setRotate(180);
    }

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
        movingObjects.remove(object);
        object.onDespawn();
        object.onDestruction();
    }

    private void clearAnimated() {
        for (IAnimated animated : animatedObjects) {
            animated.onDespawn();
            animated.onDestruction();
        }
        animatedObjects.clear();
        movingObjects.clear();
    }

    public void pacGumEaten(IAnimated gum) {
        nbGums--;
        removeAnimated(gum);
        if (nbGums <= 0) {
            levelManager.nextLevel();        
        }
    }

    /**
     * Méthode appelée lorsque Pac-Man mange une méga-gomme.
     * On utilise la même logique de base qu'une pac-gomme classique.
     */
    public void megaPacGumEaten(IAnimated gum) {
        nbGums--;
        removeAnimated(gum);

        // Tous les fantômes deviennent vulnérables
        for (IAnimated animated : animatedObjects) {
            if (animated instanceof Fantomes ghost) {
                ghost.setState(new GhostVulnerableState());
            }
        }
    }

    /**
     * Méthode appelée lorsque Pac-Man mange un bonus.
     * Le bonus est retiré de la liste des objets animés.
     * 
     * @param bonus Le bonus qui a été mangé.
     */
    public void bonusEaten(Object bonus) {
        if (bonus instanceof IAnimated animated) {
            removeAnimated(animated);
        }
    }


    public void playerIsDead() {
        gameOver("YOU HAVE BEEN KILLED!");
    }

    private void gameOver(String message) {
        animation.stop();
        controller.gameOver(message);
    }

    public Pacman getPlayer() {
        return player;
    }

    private void placeAnimatedAtRandomEmptyCell(IAnimated animated) {
        List<Cell> spawnable = gameMap.getEmptyCells();
        if (spawnable.isEmpty()) return;

        Cell cell = spawnable.get(RANDOM.nextInt(spawnable.size()));
        int cellSize = spriteStore.getSpriteSize();

        int centeredX = cell.getColumn() * cellSize + (cellSize - animated.getWidth()) / 2;
        int centeredY = cell.getRow() * cellSize + (cellSize - animated.getHeight()) / 2;

        animated.setX(centeredX);
        animated.setY(centeredY);
    }

    public void resetRound() {
        stopMoving();
        for (IAnimated a : movingObjects) {
            a.setHorizontalSpeed(0);
            a.setVerticalSpeed(0);
        }

        // Repositionne Pac-Man
        placeAnimatedAtRandomEmptyCell(player);

        // Repositionne tous les fantômes
        for (IAnimated a : animatedObjects) {
            if (a instanceof Fantomes g) {
                placeAnimatedAtRandomEmptyCell(g);
            }
        }

        // Invincibilité pour éviter de mourir instantanément
        player.setInvincibleForMillis(2000);
    }
    
}
