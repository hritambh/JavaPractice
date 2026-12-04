package DSA.Graphs;

import java.util.*;

public class BFS_LC_1091 {
    static int best;
    public static void main(String[] args) {
        int[][] grid = {{0,0,0},{1,1,0},{1,1,0}};
//            0 0 0
//            1 1 0
//            1 1 0
//      Output: 4
        System.out.println(shortestPathBinaryMatrix(grid));
    }


        public static int shortestPathBinaryMatrix(int[][] grid) {
            int n = grid.length;

            if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1) {
                return -1;
            }

            int[][] dirs = {
                    {-1, -1}, {-1, 0}, {-1, 1},
                    {0, -1},           {0, 1},
                    {1, -1},  {1, 0},  {1, 1}
            };

            Queue<int[]> queue = new LinkedList<>();

            queue.offer(new int[]{0, 0});
            grid[0][0] = 1; // Mark visited
//            System.out.println("Queue is --- " +
//                    queue.stream()
//                            .map(arr -> Arrays.toString(arr))
//                            .toList());

            int steps = 1;

            while (!queue.isEmpty()) {

                int size = queue.size();
                System.out.println("Queue is --- " +
                        queue.stream()
                                .map(arr -> Arrays.toString(arr))
                                .toList() + ":: size "+ size);

                for (int i = 0; i < size; i++) {

                    int[] curr = queue.poll();
                    System.out.println("Current is :: " + Arrays.toString(curr));

                    int r = curr[0];
                    int c = curr[1];

                    if (r == n - 1 && c == n - 1) {
                        return steps;
                    }

                    for (int[] dir : dirs) {

                        int nr = r + dir[0];
                        int nc = c + dir[1];

                        if (nr < 0 || nc < 0 ||
                                nr >= n || nc >= n ||
                                grid[nr][nc] != 0) {
                            continue;
                        }

                        grid[nr][nc] = 1; // Mark visited
                        queue.offer(new int[]{nr, nc});
                    }
                }

                steps++;
            }

            return -1;
        }

}




//        x-1,y-1   x-1,y   x-1,y+1
//        x,y-1       x,y   x,y+1
//        x+1,y-1   x+1,y    x+1,y+1
