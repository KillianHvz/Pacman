package fr.univartois.butinfo.r304.pacman.model.bonus; // 1. Package corrigé

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacGommes; // 2. Import ajouté
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.animated.Fantomes;
import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class Bonus extends AbstractAnimated {

    public Bonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    public void applyTo(Pacman pacman) {
        // Cette ligne fonctionnera une fois l'étape 2 réalisée
        pacman.setSpeed(pacman.getSpeed() * 1.5); 
    }

    @Override
    public void collideWithPacman(Pacman pacman) {
        applyTo(pacman);
        // TODO: Ajouter ici la logique pour se supprimer (ex: game.remove(this))
    }

    // 3. J'ai retiré @Override ici car AbstractAnimated ne connait pas cette méthode
    public void collideWithBonus(Bonus bonus) {
        // Un bonus ne fait rien avec un autre bonus
    }

    @Override
    public boolean onStep(long duree) {
        return false;
    }

    @Override
    public void collideWithFantomes(Fantomes fantome) {
        // Les fantômes ignorent les bonus
    }

    @Override
    public void collideWithPacGommes(PacGommes gomme) {
        // Un bonus n'interagit pas avec les gommes
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        // Cette méthode sert souvent de "point d'entrée" pour le Visitor pattern
        // Si tu ne sais pas quoi mettre, laisse le throw pour l'instant
        // ou utilise : other.collideWithBonus(this); (si l'interface le permet)
    }
}