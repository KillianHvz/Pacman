package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class Fantomes extends AbstractAnimated {
	
	private enum Couleurs{
		ROUGE,ROSE,BLEU,ORANGE;
	}
	
	private Couleurs couleur;
	private long changerDelai = 2000L;
	private long dernierChangement = 0L;
	private double vitesseBase = 100.0;
	
	public Fantomes(PacmanGame game, double xPosition, double yPosition, Sprite sprite, Couleurs couleur) {
        super(game, xPosition, yPosition, sprite);
        this.couleur = couleur;
    }
	
	public Couleurs getCouleur() {
		return couleur;
	}

	public void setCouleur(Couleurs couleur) {
		this.couleur = couleur;
	}



	@Override
	public void onCollisionWith(IAnimated other) {
		// TODO Auto-generated method stub
		
    }
}
