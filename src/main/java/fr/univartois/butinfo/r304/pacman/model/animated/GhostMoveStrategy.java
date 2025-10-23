package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;

/**
 * Strategy interface for ghost movement.
 */
public interface GhostMoveStrategy {
    /**
     * Defines how the ghost moves each step.
     * @param ghost The ghost to move
     * @param duree The time delta
     * @return true if the ghost moved, false otherwise
     */
    boolean move(Fantomes ghost, long duree);
}
