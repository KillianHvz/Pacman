package fr.univartois.butinfo.r304.pacman.model.map;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import java.util.Random;
public class MapGenerator implements ILabyrinthe {
   private final ISpriteStore spriteStore;
   public MapGenerator(ISpriteStore spriteStore) {
       this.spriteStore = spriteStore;
   }
   /*
 * (non-Javadoc)
 *
 * @see fr.univartois.butinfo.r304.pacman.model.map.ILabyrinthe#generateMap(int, int)
 */
@Override
public GameMap generateMap(int height, int width) {
       GameMap map = new GameMap(height, width);
       Sprite wallSprite = spriteStore.getSprite("wall");
       Sprite pathSprite = spriteStore.getSprite("path");
       Wall wall = new Wall(wallSprite);
       Random random = new Random();
       // Bordures
       for (int row = 0; row < height; row++) {
           for (int col = 0; col < width; col++) {
               if (row == 0 || row == height - 1 || col == 0 || col == width - 1) {
                   map.setAt(row, col, new Cell(wall));
               } else {
                   map.setAt(row, col, new Cell(pathSprite));
               }
           }
       }
       // Murs internes (10%), mais pas bloquer l'accès
       for (int row = 1; row < height - 1; row++) {
           for (int col = 1; col < width - 1; col++) {
               if (random.nextDouble() < 0.1 && map.getAt(row, col).isEmpty()) {
                   if (isSafeToPlaceWall(map, row, col)) {
                       map.setAt(row, col, new Cell(wall));
                   }
               }
           }
       }
       return map;
   }
   private boolean isSafeToPlaceWall(GameMap map, int row, int col) {
       int freeNeighbors = 0;
       int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};
       for (int[] dir : directions) {
           int r = row + dir[0];
           int c = col + dir[1];
           if (r > 0 && c > 0 && r < map.getHeight()-1 && c < map.getWidth()-1) {
               if (map.getAt(r, c).isEmpty()) freeNeighbors++;
           }
       }
       return freeNeighbors >= 2;
   }
}
