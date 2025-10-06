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

        // Loop through all cells
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                // Place walls on the borders
                if (row == 0 || row == height - 1 || col == 0 || col == width - 1) {
                    Sprite wallSprite = new Sprite(
                        Bindings.createObjectBinding(() ->
                            new Image(Sprite.class.getResource(
                                "/fr/univartois/butinfo/r304/pacman/view/sprites/wall.png"
                            ).toExternalForm())
                        )
                    ) {
                        @Override
                        public void destroy() {
                            // Rien à libérer pour une image statique
                        }
                    };

                    Wall wall = new Wall(wallSprite);
                    map.setAt(row, col, new Cell(wall));
                }
            }
        }

        return map;
    }
}
