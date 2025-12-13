package fr.univartois.butinfo.r304.pacman.model.animated;

public class PacmanInvulnerable implements EtatPacman {

    public PacmanInvulnerable() {}

    @Override
    public void collisionAvecFantome(Pacman pacman, Fantomes ghost) {
        if (ghost.isVulnerable()) {
            pacman.getScore().set(pacman.getScore().get() + 200);
            ghost.setDestroyed(true);
            ghost.getGame().removeAnimated(ghost);
        }
        
    }
}