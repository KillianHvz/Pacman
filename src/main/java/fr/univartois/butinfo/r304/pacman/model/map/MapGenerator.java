package fr.univartois.butinfo.r304.pacman.model.map;

import javafx.scene.image.Image;
import javafx.beans.binding.Bindings;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class MapGenerator {

    /**
     * Generates a GameMap with walls around the borders.
     *
     * @param height Number of rows
     * @param width  Number of columns
     * @return the generated GameMap
     */
    public GameMap generateMap(int height, int width) {
        GameMap map = new GameMap(height, width);

        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                if (row == 0 || row == height - 1 || col == 0 || col == width - 1) {
                    createWallAt(map, row, col);
                } 
                else if (shouldPlaceInternalWall(row, col, height, width)) {
                    createWallAt(map, row, col);
                } 
                
                else {
                    createEmptyCell(map, row, col);
                }
            }
        }

        return map;
    }
    private boolean shouldPlaceInternalWall(int row, int col, int height, int width) {
        return Math.random() < 0.4;
    }
    private void createWallAt(GameMap map, int row, int col) {
        Sprite wallSprite = new Sprite(
            Bindings.createObjectBinding(() ->
                new Image(Sprite.class.getResource(
                    "/fr/univartois/butinfo/r304/pacman/view/sprites/wall.png"
                ).toExternalForm())
            )
        ) {
            @Override
            public void destroy() {
            }
        };

        Wall wall = new Wall(wallSprite);
        Cell cell = new Cell(wall);
        map.setAt(row, col, cell);
    }
    private void createEmptyCell(GameMap map, int row, int col) {
        Sprite emptySprite = new Sprite(
            Bindings.createObjectBinding(() ->
                new Image(Sprite.class.getResource(
                    "/fr/univartois/butinfo/r304/pacman/view/sprites/empty.png"
                ).toExternalForm())
            )
        ) {
            @Override
            public void destroy() {
            }
        };

        Cell cell = new Cell(emptySprite);
        map.setAt(row, col, cell);
    }

}
