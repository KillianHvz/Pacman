package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

/**
 * La classe BordersWall génère une carte vide entourée de murs.
 *
 * @author enzo.lebas
 * @version 0.1.0
 */
public class BordersWall implements ILabyrinthe {

    private final ISpriteStore spriteStore;

    public BordersWall(ISpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    @Override
    public GameMap generateMap(int rows, int columns) {
        GameMap map = new GameMap(rows, columns);

        Sprite wallSprite = spriteStore.getSprite("wall");
        Sprite pathSprite = spriteStore.getSprite("path");

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                
                if (row == 0 || row == rows - 1 || col == 0 || col == columns - 1) {
                    // On crée un objet Wall pour que ce soit un obstacle solide
                    Wall wall = new Wall(wallSprite);
                    map.setAt(row, col, new Cell(wall));
                    
                } else {
                    map.setAt(row, col, new Cell(pathSprite));
                }
            }
        }
        return map;
    }
}