package fr.univartois.butinfo.r304.pacman.model;

import fr.univartois.butinfo.r304.pacman.model.map.ILabyrinthe;
import fr.univartois.butinfo.r304.pacman.model.map.ClassicMapGenerator;
import fr.univartois.butinfo.r304.pacman.model.animated.GhostMoveStrategy;
import fr.univartois.butinfo.r304.pacman.model.animated.ChasingGhostMoveStrategy;
import fr.univartois.butinfo.r304.pacman.model.bonus.IBonus;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;

/**
 * Factory for the "Hard" difficulty level.
 * Features:
 * - Classic Labyrinth (lots of walls)
 * - Chasing Ghosts (they follow Pac-Man)
 * - High Speed
 * - Rare Bonuses
 */
public class HardLevelFactory implements GameElementFactory {

    /**
     * The sprite store used to retrieve images for the map generation.
     */
    private final ISpriteStore spriteStore;

    /**
     * Creates a new HardLevelFactory.
     *
     * @param spriteStore The sprite provider used to generate the map.
     */
    public HardLevelFactory(ISpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    @Override
    public ILabyrinthe createLabyrinthGenerator() {
        // We use the Classic map (complex)
        return new ClassicMapGenerator(spriteStore);
    }

    @Override
    public GhostMoveStrategy createGhostMoveStrategy() {
        // HARD MODE: Ghosts chase the player!
        return new ChasingGhostMoveStrategy();
    }

    @Override
    public IBonus createBonusStrategy() {
        // Returns null because the Game Loop handles creation via BonusFactory
        return null;
    }

    @Override
    public int getInitialGhostSpeed() {
        // Fast ghosts!
        return 4;
    }

    @Override
    public int getBonusFrequency() {
        // 500 frames = Very rare bonuses
        return 500;
    }
}