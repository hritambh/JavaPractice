package Interviews.Idfc;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class RottenTomatoes {
    public static void main(String[] args) {
        int[][] grid = {
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
            };

        int time = calculateTime(grid);
        System.out.println("Final time taken :: " + time);

    }

    private static int calculateTime(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();

        int fresh = 0;
        int time = 0;

        // Find all initially rotten and fresh oranges
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (grid[i][j] == 2) {
                    queue.offer(new int[]{i, j});
                }

                if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        System.out.println("Fresh count ::"+fresh );
        for (int[] arr : queue) {
            System.out.println(Arrays.toString(arr));
        }

        int[][] directions = {
                {-1, 0},
                {1, 0},
                {0, -1},
                {0, 1}
        };

        while (!queue.isEmpty() && fresh > 0) {

            int size = queue.size();
            System.out.println("Queue size is ::" + size);

            for (int k = 0; k < size; k++) {

                int[] current = queue.poll();

                int i = current[0];
                int j = current[1];

                for (int[] dir : directions) {

                    int ni = i + dir[0];
                    int nj = j + dir[1];

                    if (ni >= 0 && ni < rows &&
                            nj >= 0 && nj < cols &&
                            grid[ni][nj] == 1) {

                        grid[ni][nj] = 2;
                        fresh--;

                        queue.offer(new int[]{ni, nj});
                    }
                }
            }

            time++;
        }

        return fresh == 0 ? time : -1;
    }

}
