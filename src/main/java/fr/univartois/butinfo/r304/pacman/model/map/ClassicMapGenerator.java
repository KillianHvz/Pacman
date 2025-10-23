package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

/**
 * Cette classe crée une carte "classique" pour le jeu Pac-Man.
 * 
 * La carte contient :
 * - des murs tout autour (bordure)
 * - des murs à l'intérieur (horizontaux et verticaux)
 * - une zone vide au centre pour les fantômes
 * - un tunnel qui relie la gauche et la droite
 * 
 * Cette classe correspond à la question 11 du TP (variante de labyrinthe).
 * 
 * @author Yeleen
 */
public class ClassicMapGenerator implements ILabyrinthe {

    /** Sert à récupérer les images (sprites) utilisées pour les murs. */
    private final ISpriteStore spriteStore;

    /**
     * Crée un nouveau générateur de carte.
     * 
     * @param spriteStore Objet qui permet de récupérer les sprites du jeu.
     */
    public ClassicMapGenerator(ISpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    /**
     * Génère une carte avec des murs, une zone centrale et un tunnel.
     * 
     * @param height Nombre de lignes de la carte.
     * @param width  Nombre de colonnes de la carte.
     * @return La carte générée.
     */
    @Override
    public GameMap generateMap(int height, int width) {
        GameMap map = new GameMap(height, width);
        Sprite wallSprite = spriteStore.getSprite("wall");

        // Crée les murs autour du contour
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                boolean isBorder = (row == 0 || row == height - 1 || col == 0 || col == width - 1);
                if (isBorder) {
                    map.setAt(row, col, new Cell(new Wall(wallSprite)));
                }
            }
        }

        // Ajoute des murs horizontaux à l'intérieur
        for (int row = 2; row < height - 2; row += 4) {
            for (int col = 1; col < width - 1; col++) {
                if (col % 3 != 0) {
                    map.setAt(row, col, new Cell(new Wall(wallSprite)));
                }
            }
        }

        // Ajoute des murs verticaux pour rendre la carte symétrique
        for (int col = 3; col < width - 3; col += 4) {
            for (int row = 1; row < height - 1; row++) {
                if (row % 4 != 0) {
                    map.setAt(row, col, new Cell(new Wall(wallSprite)));
                }
            }
        }

        // Crée une zone vide au centre (pour les fantômes)
        int centerRow = height / 2;
        int centerCol = width / 2;
        for (int r = centerRow - 1; r <= centerRow + 1; r++) {
            for (int c = centerCol - 2; c <= centerCol + 2; c++) {
                map.setAt(r, c, new Cell(r, c)); // cellule vide
            }
        }

        // Ajoute un tunnel reliant la gauche et la droite
        map.setAt(centerRow, 0, new Cell(centerRow, 0));           // vide à gauche
        map.setAt(centerRow, width - 1, new Cell(centerRow, width - 1)); // vide à droite

        return map;
    }
}

