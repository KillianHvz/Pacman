package fr.univartois.butinfo.r304.pacman.model;

import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;
import fr.univartois.butinfo.r304.pacman.model.animated.Fantomes;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public interface GameElementFactory {
    Pacman createPacman(PacmanGame game, double x, double y, Sprite sprite, int initialLives);
    Fantomes createGhost(PacmanGame game, double x, double y, Sprite sprite, Fantomes.Couleurs couleur);
}
