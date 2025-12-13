package fr.univartois.butinfo.r304.pacman.model.state;

import fr.univartois.butinfo.r304.pacman.model.animated.Fantomes;
import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;
import fr.univartois.butinfo.r304.pacman.model.movesStrategy.FleeingGhostMoveStrategy;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

public class GhostVulnerableState extends AbstractGhostState {

    // On reste bleu fixe pendant 7 secondes
    private static final long VULNERABLE_DURATION = 7000; 

    @Override
    public void onEnter(Fantomes ghost) {
        ghost.setVulnerable(true);
        ghost.setBaseSpeed(55.0);
        ghost.setMoveStrategy(new FleeingGhostMoveStrategy());

        // Changement de Sprite (Bleu / Afraid)
        Sprite sprite = ghost.getGame().getSpriteStore().getSprite("ghosts/afraid/1");
        ghost.setSprite(sprite);

        // Réduction de la taille
        int cellSize = ghost.getGame().getSpriteStore().getSpriteSize();
        sprite.setWidth((int) (cellSize * 0.6));
        sprite.setHeight((int) (cellSize * 0.6));

        //Timer de transition
        PauseTransition timer = new PauseTransition(Duration.millis(VULNERABLE_DURATION));
        timer.setOnFinished(e -> {
            // Si le fantôme n'a pas été mangé entre temps
            if (!ghost.isDestroyed()) {
                ghost.setState(new GhostBecomingInvulnerable());
            }
        });
        timer.play();
    }

    @Override
    public void onCollideWithPacman(Fantomes ghost, Pacman pacman) {
        //Score
        pacman.getScore().set(pacman.getScore().get() + 200);

        //Le fantôme est mangé
        ghost.setDestroyed(true);
        ghost.getGame().removeAnimated(ghost); 

        // Timer avant réapparition (Respawn)
        PauseTransition respawnTimer = new PauseTransition(Duration.seconds(3));
        respawnTimer.setOnFinished(e -> {
            ghost.respawn(); 
            // On le rajoute dans le jeu
            ghost.getGame().addAnimated(ghost);
            // On le force en état normal
            ghost.setState(new GhostInvulnerableState());
        });
        respawnTimer.play();
    }
}