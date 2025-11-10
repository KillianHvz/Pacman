package fr.univartois.butinfo.r304.pacman.model.animated;


import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacGommes;




public class Pacman extends AbstractAnimated {
   
    private final IntegerProperty lives;
    private final IntegerProperty score;
    private EtatPacman etatActuel;


    @Override
    public void onCollisionWith(IAnimated other) {
        collidedWith(other);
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
        if (other instanceof PacGommes) {
            if (isOnSameTile(other)) {
                score.set(score.get() + 10);
                game.pacGumEaten(other);
            }
        }
        else if (other instanceof Fantomes) {
            // Empêche les pertes multiples d’un coup
            if (!isInvincible()) {
                loseLife();
                if (lives.get() > 0) {
                    // relance de manche, sans recréer la carte ni les gommes
                    game.resetRound();
                } else {
                    game.playerIsDead();
                }
            }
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


}

