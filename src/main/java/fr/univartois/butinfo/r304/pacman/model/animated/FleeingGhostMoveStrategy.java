package fr.univartois.butinfo.r304.pacman.model.animated;

/**
 * Stratégie : le fantôme "fuit" Pac-Man en changeant souvent de direction.
 * 
 * (Version simple pour débutants)
 * 
 * @author Yeleen
 */
public class FleeingGhostMoveStrategy implements GhostMoveStrategy {

    @Override
    public boolean move(Fantomes ghost, long duree) {
        // Fait avancer le fantôme normalement
        ghost.superStep(duree);

        // Compte le temps depuis le dernier changement
        ghost.incrementDernierChangement(duree);

        // Le fantôme fuit : il change plus souvent de direction
        if (ghost.getDernierChangement() > ghost.getChangerDelai() / 2) {
            double speed = 200.0;

            // Change d'axe aléatoirement
            if (Math.random() < 0.5) {
                ghost.setHorizontalSpeed(Math.random() < 0.5 ? -speed : speed);
                ghost.setVerticalSpeed(0);
            } else {
                ghost.setVerticalSpeed(Math.random() < 0.5 ? -speed : speed);
                ghost.setHorizontalSpeed(0);
            }

            ghost.resetDernierChangement();
        }

        return true;
    }
}
