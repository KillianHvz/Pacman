package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

public class GhostVulnerableState extends AbstractGhostState {

    private static final long VULNERABLE_DURATION = 9000;
    

    @Override
    public void onEnter(Fantomes ghost) {
        // Devient vulnérable
        ghost.setVulnerable(true);
        
        // Sprite bleu + vitesse réduite
        Sprite sprite = ghost.game.getSpriteStore().getSprite("ghosts/afraid/1");
        ghost.setSprite(sprite);

        // Même logique que pour Pacman : réduire la taille
        int cellSize = ghost.game.getSpriteStore().getSpriteSize();
        sprite.setWidth((int) (cellSize * 0.6));
        sprite.setHeight((int) (cellSize * 0.6));
        ghost.setBaseSpeed(55.0);
        ghost.setMoveStrategy(new FleeingGhostMoveStrategy());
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
                ghost.setBaseSpeed(50.0);
                ghost.setMoveStrategy(new RandomGhostMoveStrategy());
            }
        });
        timer.play();
    }

    @Override
    public void onCollideWithPacman(Fantomes ghost, Pacman pacman) {
        // Pacman mange le fantôme vulnérable -> +50 points
        pacman.getScore().set(pacman.getScore().get() + 50);

        // Le fantôme disparaît
        ghost.setDestroyed(true);
        // désactive les collisions
     // Timer avant réapparition
        PauseTransition respawnTimer = new PauseTransition(Duration.seconds(3));
        respawnTimer.setOnFinished(e -> {
            ghost.respawn();// Retour au spawn + état normal
            ghost.game.addAnimated(ghost);  // Réintégration dans le jeu
        });
        respawnTimer.play();
    }

    @Override
    public void onLeave(Fantomes ghost) {
    }
}
