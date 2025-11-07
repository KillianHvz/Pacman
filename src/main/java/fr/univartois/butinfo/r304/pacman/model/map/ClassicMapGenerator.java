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
 *
 * Cette classe correspond à la question 11 du TP (variante de labyrinthe).
 *
 * @author Yeleen
 */

public class ClassicMapGenerator implements ILabyrinthe {

    private final ISpriteStore spriteStore;

    public ClassicMapGenerator(ISpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    @Override
    public GameMap generateMap(int height, int width) {
        // 1) Base saine : toutes les cellules ont déjà un sprite non-null
        GameMap map = new MapGenerator(spriteStore).generateMap(height, width);

        Sprite wallSprite = spriteStore.getSprite("wall");
        // Si jamais "wall" était introuvable dans le spritesheet, on évite une autre NPE
        if (wallSprite == null) {
            throw new IllegalStateException("Sprite 'wall' introuvable dans le SpriteStore.");
        }

        // Définition de la zone centrale et du tunnel pour "exclusions" (on n'y met PAS de mur)
        int centerRow = height / 2;
        int centerCol = width / 2;
        // Zone fantômes : un petit rectangle au centre
        final int minR = Math.max(1, centerRow - 1);
        final int maxR = Math.min(height - 2, centerRow + 1);
        final int minC = Math.max(1, centerCol - 2);
        final int maxC = Math.min(width - 2, centerCol + 2);

        // Bordure : on pose des murs sauf pour les 2 bouches de tunnel (gauche/droite sur la ligne centerRow)
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                boolean isBorder = (row == 0 || row == height - 1 || col == 0 || col == width - 1);

                // On exclut les ouvertures du tunnel (gauche/droite sur la ligne centrale)
                boolean isTunnelMouth = (row == centerRow) && (col == 0 || col == width - 1);

                if (isBorder && !isTunnelMouth) {
                    map.setAt(row, col, new Cell(new Wall(wallSprite)));
                }
            }
        }

        // Murs horizontaux internes (avec exclusions : zone centrale + bouches de tunnel)
        for (int row = 2; row < height - 2; row += 4) {
            for (int col = 1; col < width - 1; col++) {

                // Exclure la zone centrale
                boolean inCenterZone = (row >= minR && row <= maxR && col >= minC && col <= maxC);
                // Exclure les bouches du tunnel
                boolean isTunnelMouth = (row == centerRow) && (col == 0 || col == width - 1);

                if (!inCenterZone && !isTunnelMouth) {
                    if (col % 3 != 0) {
                        map.setAt(row, col, new Cell(new Wall(wallSprite)));
                    }
                }
            }
        }

        // Murs verticaux internes (même exclusions)
        for (int col = 3; col < width - 3; col += 4) {
            for (int row = 1; row < height - 1; row++) {
                boolean inCenterZone = (row >= minR && row <= maxR && col >= minC && col <= maxC);
                boolean isTunnelMouth = (row == centerRow) && (col == 0 || col == width - 1);

                if (!inCenterZone && !isTunnelMouth) {
                    if (row % 4 != 0) {
                        map.setAt(row, col, new Cell(new Wall(wallSprite)));
                    }
                }
            }
        }
        return map;
    }
}
