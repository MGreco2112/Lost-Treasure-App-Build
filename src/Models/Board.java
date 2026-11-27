package Models;


import java.util.List;
import java.util.Map;

public class Board {
    public static final int X_BOUND = 8;
    public static final int Y_BOUND = 8;
    public static final int GRID_BOUND = 9;
//    public static final int NUM_PORTS = 8;

//    public final int[][] PORTS = new int[NUM_PORTS][3];
    private final SectorDepth[] mapDepth = new SectorDepth[X_BOUND * Y_BOUND];

    public Board(int[][][] depthChart) {
        for (int i = 0; i < depthChart.length; i++) {
            for (int j = 0; j < depthChart[i].length; j++) {
                mapDepth[i] = new SectorDepth(depthChart[i][j]);
            }
        }

    }

    public int getDepth(int mapSquare, int index) {
        return mapDepth[mapSquare].getDepth(index);
    }


    public class SectorDepth {

        private int[] depthGrid;

        public SectorDepth(int[] depth) {
            depthGrid = depth;
        }

        public int getDepth(int index) {
            if (index < depthGrid.length && index > 0) {
                return depthGrid[index];
            }

            return -1;
        }
    }
}
