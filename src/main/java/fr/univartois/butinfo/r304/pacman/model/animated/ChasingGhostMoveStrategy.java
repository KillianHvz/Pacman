package fr.univartois.butinfo.r304.pacman.model.animated;

/**
 * Stratégie : le fantôme "poursuit" Pac-Man en changeant parfois de direction
 * pour simuler une recherche active.
 * 
 * (Version simple pour débutants)
 * 
 * @author Yeleen
 */
public class ChasingGhostMoveStrategy implements GhostMoveStrategy {

    @Override
    public boolean move(Fantomes ghost, long duree) {
        // Fait avancer le fantôme normalement
        ghost.superStep(duree);

        // Compte le temps depuis le dernier changement
        ghost.incrementDernierChangement(duree);

        // Toutes les 2 secondes environ, le fantôme change légèrement de direction
        if (ghost.getDernierChangement() > ghost.getChangerDelai()) {
            double speed = 200.0;

            // 50% de chance de changer d'axe
            if (Math.random() < 0.5) {
                ghost.setHorizontalSpeed(0);
                ghost.setVerticalSpeed(Math.random() < 0.5 ? speed : -speed);
            } else {
                ghost.setVerticalSpeed(0);
                ghost.setHorizontalSpeed(Math.random() < 0.5 ? speed : -speed);
            }

            ghost.resetDernierChangement();
        }

        return true;
    }
}
