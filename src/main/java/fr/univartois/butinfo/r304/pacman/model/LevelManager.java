package fr.univartois.butinfo.r304.pacman.model;
/**
 * Gère le niveau actuel du jeu et fournit la fabrique associée.
 * Permet aussi de passer au niveau supérieur.
 * 
 * @author Lebas Enzo
 */
public class LevelManager {

    /** Numéro du niveau en cours. */
    private int level = 1;

    /**
     * Retourne la fabrique correspondant au niveau donné.
     */
    public GameElementFactory getFactoryLevel(int level) {
        return switch (level) {
            case 1 -> new EasyLevelFactory();
            case 2 -> new HardLevelFactory();
            default -> new EasyLevelFactory();
        };
    }

    /**
     * Passe au niveau suivant et renvoie sa fabrique.
     */
    public GameElementFactory nextLevel() {
        level++;
        return getFactoryLevel(level);
    }

    /**
     * @return le niveau actuel.
     */
    public int getLevel() {
        return level;

    }

}