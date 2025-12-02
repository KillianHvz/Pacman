package fr.univartois.butinfo.r304.pacman.model;

import fr.univartois.butinfo.r304.pacman.model.map.ILabyrinthe;
import fr.univartois.butinfo.r304.pacman.model.map.ClassicMapGenerator;
import fr.univartois.butinfo.r304.pacman.model.animated.GhostMoveStrategy;
import fr.univartois.butinfo.r304.pacman.model.animated.RandomGhostMoveStrategy;
import fr.univartois.butinfo.r304.pacman.model.bonus.IBonus;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;

/**
 * Factory for the "Easy" difficulty level.
 * Configures the game with a standard map, random ghost movements, 
 * and frequent bonuses.
 */
public class EasyLevelFactory implements GameElementFactory {

    /**
     * The sprite store used to retrieve images for the map generation.
     */
    private final ISpriteStore spriteStore;

    /**
     * Creates a new EasyLevelFactory.
     *
     * @param spriteStore The sprite store used to retrieve images.
     */
    public EasyLevelFactory(ISpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    @Override
    public ILabyrinthe createLabyrinthGenerator() {
        return new ClassicMapGenerator(spriteStore); 
    }

    @Override
    public GhostMoveStrategy createGhostMoveStrategy() {
        return new RandomGhostMoveStrategy();
    }

    @Override
    public IBonus createBonusStrategy() {
        // Returns null as the actual creation is handled by the Game Loop/Controller
        // using the frequency defined below.
        return null; 
    }

    @Override
    public int getInitialGhostSpeed() {
        return 2; 
    }

    @Override
    public int getBonusFrequency() {
        return 150; 
    }
}