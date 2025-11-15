/**
 * Ce fichier fait partie du projet projet-2025-2026.
 *
 * (c) 2025 enzo.lebas
 * Tous droits réservés.
 */

package fr.univartois.butinfo.r304.pacman.model.animated;


/**
 * Le type GhostInvulnerableState
 *
 * @author enzo.lebas
 *
 * @version 0.1.0
 */
public class GhostInvulnerableState extends AbstractGhostState{
    @Override
    public void onEnter(Fantomes ghost) {
        ghost.setBaseSpeed(200.0);
    }
    
    @Override
    public void onCollideWithPacman(Fantomes ghost, Pacman pacman) {
        // Pac-Man perd une vie
        pacman.loseLife();
        if (pacman.getLives().get() <= 0)
            ghost.getGame().playerIsDead();
    }
}

