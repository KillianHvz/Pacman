package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class SimpleBorderMapGenerator implements ILabyrinthe {

    private final ISpriteStore spriteStore;

    public SimpleBorderMapGenerator(ISpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    @Override
    public GameMap generateMap(int height, int width) {
        GameMap map = new GameMap(height, width);
        Sprite wallSprite = spriteStore.getSprite("wall");

        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                if (row == 0 || row == height - 1 || col == 0 || col == width - 1) {
                    // Crée une cellule contenant un mur et remplace celle existante
                    Cell wallCell = new Cell(new Wall(wallSprite));
                    map.setAt(row, col, wallCell);
                }
                // sinon, laisse la cellule vide créée par GameMap
            }
        }

        return map;
    }
}
