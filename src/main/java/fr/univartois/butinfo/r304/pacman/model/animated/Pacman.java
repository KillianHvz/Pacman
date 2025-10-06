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
            score.set(score.get() + 10);
            game.pacGumEaten(other);
        }
        else if (other instanceof Fantomes) {
            loseLife();
            if (lives.get() <= 0) {
                game.playerIsDead();
            }
        }
    }  
}

