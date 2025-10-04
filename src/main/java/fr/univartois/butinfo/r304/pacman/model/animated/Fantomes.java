package fr.univartois.butinfo.r304.pacman.model.animated;
import java.util.concurrent.ThreadLocalRandom;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class Fantomes extends AbstractAnimated {
	
	public enum Couleurs{
		ROUGE,ROSE,BLEU,ORANGE;
	}
	
	private Couleurs couleur;
	private long changerDelai = 2000L;
	private long dernierChangement = 0L;
	private double vitesseBase = 100.0;
	
	public Fantomes(PacmanGame game, double xPosition, double yPosition, Sprite sprite, Couleurs couleur) {
        super(game, xPosition, yPosition, sprite);
        this.couleur = couleur;
        chooseRandomDirection();
    }
	
	public Couleurs getCouleur() {
		return couleur;
	}

	public void setCouleur(Couleurs couleur) {
		this.couleur = couleur;
	}

	public void setChangeDelay(long changerDelai) {
        if (changerDelai < 0) {
            throw new IllegalArgumentException("changeDelay must be >= 0");
        }
        this.changerDelai = changerDelai;
    }

	public void setBaseSpeed(double vitesseBase) {
        this.vitesseBase = vitesseBase;
    }

	private void chooseRandomDirection() {
		ThreadLocalRandom rnd = ThreadLocalRandom.current();

		// Réinitialise les vitesses à 0
		horizontalSpeed = 0;
		verticalSpeed = 0;

		// Tire au sort : 0 -> horizontal, 1 -> vertical
		int axis = rnd.nextInt(2);

		// Tire au sort : 1 → positif, -1 → négatif
		int sign = rnd.nextBoolean() ? 1 : -1;

		// Applique la direction sur l'axe choisi
		double speed = vitesseBase * sign;

		switch (axis) {
			case 0 -> horizontalSpeed = speed;
			case 1 -> verticalSpeed = speed;
        }
    }

	@Override
	public void onCollisionWith(IAnimated other) {
		// Change de direction aléatoirement lors d'une collision avec un mur ou pacman
		
    }

	@Override
    public boolean onStep(long duree) {
        boolean moved = super.onStep(duree);
        dernierChangement += duree;
        if (dernierChangement >= changerDelai) {
            chooseRandomDirection();
            dernierChangement = 0L;
        }
        return moved;
    }
}
