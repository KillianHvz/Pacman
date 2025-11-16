/**
 * Ce fichier fait partie du projet projet-2025-2026.
 *
 * (c) 2025 enzo.lebas
 * Tous droits réservés.
 */

package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.view.Sprite;

/**
 * La classe GhostBecomingInvulnerable
 *
 * @author enzo.lebas
 *
 * @version 0.1.0
 */
public class GhostBecomingInvulnerable extends AbstractGhostState {

    private static final long TRANSITION_DURATION = 2000;
    private long startTime;

    @Override
    public void onEnter(Fantomes ghost) {
        String color = ghost.getCouleur().name().toLowerCase();
        ghost.setSprite(ghost.getGame().getSpriteStore().getSprite("ghosts/" + color + "/1"));
        ghost.setBaseSpeed(120.0);
        startTime = System.currentTimeMillis();
    }

    @Override
    public void onCollideWithPacman(Fantomes ghost, Pacman pacman) {
        // Pac-Man peut encore le manger pendant cette période
        pacman.getScore().set(pacman.getScore().get() + 200);
        ghost.setState(new FleeingGhostState());
    }
    @Override
    public void onLeave(Fantomes ghost) {
        if (System.currentTimeMillis() - startTime > TRANSITION_DURATION) {
            ghost.setState(new GhostInvulnerableState());
        }
    }
}

