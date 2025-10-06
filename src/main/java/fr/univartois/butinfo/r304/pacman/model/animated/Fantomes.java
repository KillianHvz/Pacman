package fr.univartois.butinfo.r304.pacman.model.animated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class Fantomes extends AbstractAnimated {
	
	private enum Couleurs{
		ROUGE,ROSE,BLEU,ORANGE;
	}
	
	private Couleurs couleur;
	
	public Fantomes(PacmanGame game, double xPosition, double yPosition, Sprite sprite, Couleurs couleur) {
        super(game, xPosition, yPosition, sprite);
        this.couleur = couleur;
    }
	
	public Couleurs getCouleur() {
		return couleur;
	}
}
