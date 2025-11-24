package fr.univartois.butinfo.r304.pacman.model;

import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;
import fr.univartois.butinfo.r304.pacman.model.animated.Fantomes;
import fr.univartois.butinfo.r304.pacman.model.animated.RandomGhostMoveStrategy;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class ConcreteGameElementFactory implements GameElementFactory {

    @Override
    public Pacman createPacman(PacmanGame game, double x, double y, Sprite sprite, int initialLives) {
        return new Pacman(game, x, y, sprite, initialLives);
    }

    @Override
    public Fantomes createGhost(PacmanGame game, double x, double y, Sprite sprite, Fantomes.Couleurs couleur) {
        Fantomes ghost = new Fantomes(game, x, y, sprite, couleur);
        ghost.setMoveStrategy(new RandomGhostMoveStrategy()); // Stratégie par défaut
        return ghost;
    }
}
