package fr.univartois.butinfo.r304.pacman.model.map;

/**
 * Cette classe représente une méga-gomme sur la carte du jeu.
 * Une méga-gomme est un objet spécial que Pac-Man peut manger
 * pour obtenir un avantage temporaire.
 *
 * @author Yeleen
 */
public class MegaPacGum {

    /** La position X de la méga-gomme sur la carte. */
    private final int x;

    /** La position Y de la méga-gomme sur la carte. */
    private final int y;

    /**
     * Crée une nouvelle méga-gomme à la position donnée.
     *
     * @param x La position X.
     * @param y La position Y.
     */
    public MegaPacGum(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Retourne la position X de la méga-gomme.
     *
     * @return La position X.
     */
    public int getX() {
        return x;
    }

    /**
     * Retourne la position Y de la méga-gomme.
     *
     * @return La position Y.
     */
    public int getY() {
        return y;
    }
}