package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.map.MegaPacGum;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacGommes;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.model.bonus.IBonus; //

public class Pacman extends AbstractAnimated {

    private final IntegerProperty lives;
    private final IntegerProperty score;
    private EtatPacman etatActuel;
    private long invincibleUntilMs = 0;

    public Pacman(PacmanGame game, double xPosition, double yPosition, Sprite sprite, int initialLives) {
        super(game, xPosition, yPosition, sprite);
        this.lives = new SimpleIntegerProperty(initialLives);
        this.score = new SimpleIntegerProperty(0);
    }

    /**
     * Point d'entrée principal des collisions.
     * On utilise le Double Dispatch : on dit à l'autre objet "Tu as touché Pacman, agis en conséquence".
     */
    @Override
    public void onCollisionWith(IAnimated other) {
        // Cette ligne permet aux Bonus (via AbstractBonus) de réagir et de se supprimer
        other.collideWithPacman(this); 
        
        // On garde votre méthode interne pour gérer Gommes et Fantômes si leurs classes
        // n'ont pas encore implémenté collideWithPacman correctement.
        collidedWith(other);
    }

    /**
     * Gestion spécifique pour les objets qui n'utilisent pas encore le Double Dispatch complet.
     */
    public void collidedWith(IAnimated other) {
        // 1) MÉGA-GOMME
        if (other instanceof MegaPacGum mega) {
            score.set(score.get() + 50);
            game.megaPacGumEaten(mega);
        }
        // 2) PAC-GOMME NORMALE
        else if (other instanceof PacGommes) {
            score.set(score.get() + 10);
            game.pacGumEaten(other);
        }
        // 3) FANTOMES
        else if (other instanceof Fantomes ghost) {
            if (ghost.isVulnerable()) {
                score.set(score.get() + 500);
                game.removeAnimated(ghost);
            } else if (!isInvincible()) {
                loseLife();
                if (lives.get() > 0) {
                    game.resetRound();
                } else {
                    game.playerIsDead();
                }
            }
        }
        // 4) BONUS : On ne fait RIEN ici.
        // C'est AbstractBonus.collideWithPacman qui va gérer l'application de l'effet
        // et la suppression de l'objet via game.bonusEaten().
    }

    public IntegerProperty getLives() { return lives; }
    public IntegerProperty getScore() { return score; }

    public void loseLife() {
        if (lives.get() > 0) {
            lives.set(lives.get() - 1);
        }
    }

    public void setEtat(EtatPacman nouvelEtat) {
        this.etatActuel = nouvelEtat;
    }

    public EtatPacman getEtat() {
        return etatActuel;
    }

    public boolean isInvincible() {
        return System.currentTimeMillis() < invincibleUntilMs;
    }

    public void setInvincibleForMillis(long durationMs) {
        invincibleUntilMs = System.currentTimeMillis() + durationMs;
    }

    // Cette méthode n'est plus utile ici car c'est le Bonus qui gère la collision désormais.
    // Je la laisse vide pour satisfaire l'interface si nécessaire, ou on peut la supprimer.
    @Override
    public void collideWithBonus(IBonus bonus) {
        // Géré dans l'autre sens par AbstractBonus
    }
}