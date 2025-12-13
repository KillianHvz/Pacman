package fr.univartois.butinfo.r304.pacman.model.bonus;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class Bonus extends AbstractBonus {

    public Bonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    @Override
    public void applyTo(Pacman pacman) {
        // Exemple d'effet : augmente le score
        pacman.getScore().set(pacman.getScore().get() + 100);
    }

    @Override
    public long getDuration() {
        return 0; // Effet immédiat
    }

    @Override
    public String getBonusName() {
        return "Fruit";
    }
}