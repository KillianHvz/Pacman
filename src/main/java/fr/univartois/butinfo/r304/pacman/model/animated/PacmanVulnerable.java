package fr.univartois.butinfo.r304.pacman.model.animated;


import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

public class PacmanVulnerable implements EtatPacman {
	private static final double DUREE_INVULNERABILITE = 15;
	
	@Override
	public void collisionAvecFantome(Pacman pacman) {
		pacman.loseLife();
		if (pacman.getLives().get() > 0) {
			ISpriteStore store = pacman.getGame().getSpriteStore();

            pacman.setSprite(store.getSprite("open"));
            pacman.setEtat(new PacmanInvulnerable());

            PauseTransition timer = new PauseTransition(Duration.seconds(DUREE_INVULNERABILITE));
            timer.setOnFinished(e -> {
                pacman.setEtat(new PacmanVulnerable());
                pacman.setSprite(store.getSprite("open"));
            });
            timer.play();
        } else {
            pacman.getGame().playerIsDead();
        }
	}

}
