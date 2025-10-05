package fr.univartois.butinfo.r304.pacman.model.map;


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
                    Wall wall = new Wall(null); // no sprite for now
                    map.setAt(row, col, new Cell(wall));
                }
                // Interior cells are left empty by default
            }
        }

        return map;
    }
    
}
