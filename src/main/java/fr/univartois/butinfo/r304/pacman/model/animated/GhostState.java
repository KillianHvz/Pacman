package fr.univartois.butinfo.r304.pacman.model.animated;


public interface GhostState {
    void onEnter(Fantomes ghost);
    void onLeave(Fantomes ghost);
    void onCollideWithPacman(Fantomes ghost, Pacman pacman);
}
