package fr.univartois.butinfo.r304.pacman.model.animated;

import javafx.animation.PauseTransition;
import javafx.util.Duration;

public class GhostVulnerableState extends AbstractGhostState {

    private static final long VULNERABLE_DURATION = 7000;

    @Override
    public void onEnter(Fantomes ghost) {
        // Devient vulnérable
        ghost.setVulnerable(true);

        // Sprite bleu + vitesse réduite
        ghost.setSprite(ghost.game.getSpriteStore().getSprite("ghosts/afraid/1"));
        ghost.setBaseSpeed(150.0);

        // Timer de 7 secondes
        PauseTransition timer = new PauseTransition(Duration.millis(VULNERABLE_DURATION));
        timer.setOnFinished(e -> {
            // Si le fantôme est encore en jeu
            if (!ghost.isDestroyed()) {

                // Il redevient invulnérable
                ghost.setVulnerable(false);

                // On remet son sprite normal selon sa couleur
                String colorName = ghost.getSpriteColorName();
                ghost.setSprite(
                        ghost.game.getSpriteStore().getSprite("ghosts/" + colorName + "/1")
                );
                ghost.setBaseSpeed(200.0);
            }
        });
        timer.play();
    }

    @Override
    public void onCollideWithPacman(Fantomes ghost, Pacman pacman) {
        // Pacman mange le fantôme vulnérable -> +200 points
        pacman.getScore().set(pacman.getScore().get() + 200);

        // Le fantôme disparaît
        ghost.game.removeAnimated(ghost);
    }

    @Override
    public void onLeave(Fantomes ghost) {
    }
}
