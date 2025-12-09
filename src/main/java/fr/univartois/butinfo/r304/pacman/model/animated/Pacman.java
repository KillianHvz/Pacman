package fr.univartois.butinfo.r304.pacman.model.animated;


import fr.univartois.butinfo.r304.pacman.model.map.MegaPacGum;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacGommes;
import fr.univartois.butinfo.r304.pacman.model.animated.Fantomes;
import fr.univartois.butinfo.r304.pacman.model.bonus.IBonus;




public class Pacman extends AbstractAnimated {
   
    private final IntegerProperty lives;
    private final IntegerProperty score;
    private EtatPacman etatActuel;


    @Override
    public void onCollisionWith(IAnimated other) {
        collidedWith(other);
        other.collideWithBonus(this);
    }


   
    public Pacman(PacmanGame game, double xPosition, double yPosition, Sprite sprite, int initialLives) {
        super(game, xPosition, yPosition, sprite);
        this.lives = new SimpleIntegerProperty(initialLives);
        this.score = new SimpleIntegerProperty(0);
    }


    public IntegerProperty getLives() {
        return lives;
    }


    public IntegerProperty getScore() {
        return score;
    }
   
    public void loseLife() {
        if (lives.get() > 0) {
            lives.set(lives.get() - 1);
        }
    }

    public void collidedWith(IAnimated other) {

        // 1) MÉGA-GOMME : +50 et fantômes vulnérables
        if (other instanceof MegaPacGum mega) {
            // Score
            score.set(score.get() + 50);
            // Logique côté jeu : enlever la gomme + rendre les fantômes vulnérables
            game.megaPacGumEaten(mega);
        }

        // 2) PAC-GOMME NORMALE : +10
        else if (other instanceof PacGommes) {
            score.set(score.get() + 10);
            game.pacGumEaten(other);
        }

        // 3) FANTOMES

        else if (other instanceof Fantomes ghost) {

            if (ghost.isVulnerable()) {
                // Fantôme vulnérable : Pacman le mange
                score.set(score.get() + 500);
                game.removeAnimated(ghost);
            } else if (!isInvincible()) {
                // Fantôme normal : Pacman perd une vie
                loseLife();
                if (lives.get() > 0) {
                    game.resetRound();
                } else {
                    game.playerIsDead();
                }
            }
        }

        // 4) BONUS
        else if (other.getClass().getSimpleName().toLowerCase().contains("bonus")) {
            // Appel générique pour tout type de bonus
            other.collideWithBonus(this);
        }

    }



    public void setEtat(EtatPacman nouvelEtat) {
        this.etatActuel = nouvelEtat;
    }

    public EtatPacman getEtat() {
        return etatActuel;
    }




    private boolean isOnSameTile(IAnimated other) {
        // On récupère la cellule où se trouve Pacman
        var pacmanCell = game.getCellAt(getX(), getY());

        // Et la cellule où se trouve l'autre objet (ex: Pac-Gomme)
        var otherCell = game.getCellAt(other.getX(), other.getY());

        // On compare : même ligne ET même colonne → même case
        return pacmanCell.getRow() == otherCell.getRow()
            && pacmanCell.getColumn() == otherCell.getColumn();
    }

    private long invincibleUntilMs = 0;

    public boolean isInvincible() {
        return System.currentTimeMillis() < invincibleUntilMs;
    }

    public void setInvincibleForMillis(long durationMs) {
        invincibleUntilMs = System.currentTimeMillis() + durationMs;
    }

    @Override
    public void collideWithBonus(IBonus bonus) {
        // 1. On applique l'effet du bonus (vitesse, points, etc.)
        bonus.applyTo(this);

        // 2. On retire le bonus du jeu (on le "mange")
        // On vérifie que le bonus est bien un objet animé pour pouvoir le détruire
        if (bonus instanceof AbstractAnimated animatedBonus) {
            animatedBonus.onDestruction();
        }
    }
}

