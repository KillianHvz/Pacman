/**
 * Ce fichier fait partie du projet projet-2025-2026.
 *
 * (c) 2025 enzo.lebas
 * Tous droits réservés.
 */

package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

/**
 * Le type BordersWall
 *
 * @author enzo.lebas
 *
 * @version 0.1.0
 */
public class BordersWall implements ILabyrinthe{
    private ISpriteStore sprite;
    Sprite wallSprite = sprite.getSprite("wall");
    Sprite pathSprite = sprite.getSprite("path");
    public BordersWall(ISpriteStore sprite) {
        this.sprite = sprite;
    }
    public GameMap generateMap(int rows, int columns) {
       GameMap map = new GameMap(rows, columns);
       for (int row = 0; row < rows; row++) {
           for (int col = 0; col < columns; col++) {
               if (row == 0 || row == rows - 1 || col == 0 || col == columns - 1) {
                   map.setAt(row,col, new Cell(wallSprite));
               } 
               else {
                   map.setAt(row, col, new Cell(pathSprite));
               }
           }
    }
       return map;
    }
    /**
     * @param args
     */
    public static void main(String[] args) {
        // TODO Auto-generated method stub.
    }

}

