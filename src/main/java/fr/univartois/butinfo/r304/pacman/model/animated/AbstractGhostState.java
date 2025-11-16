package fr.univartois.butinfo.r304.pacman.model.animated;

public abstract class AbstractGhostState implements GhostState {

    @Override
    public void onEnter(Fantomes ghost) {
        // Par défaut
    }

    @Override
    public void onLeave(Fantomes ghost) {
        // Par défaut
    }

    @Override
    public abstract void onCollideWithPacman(Fantomes ghost, Pacman pacman);
}

