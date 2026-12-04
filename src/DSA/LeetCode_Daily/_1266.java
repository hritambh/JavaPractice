package DSA.LeetCode_Daily;

import java.util.Arrays;

public class _1266 {
    public static void main(String[] args) {
        int[][] points = {{1,1},{3,4},{-1,0}};
        calculateTime(points);
    }

    private static void calculateTime(int[][] points) {
        int time = 0;
        for (int i = 0; i < points.length-1; i++) {
            System.out.println("Moving from point ::" + Arrays.toString(points[i]) +" to "+ Arrays.toString(points[i + 1]));
            int[] source = points[i];
            int[] destination = points[i+1];
        }
    }
}
