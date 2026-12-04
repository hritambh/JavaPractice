package DSA.LeetCode_Daily;

public class _407_RainWater2 {
    public static void main(String[] args) {
//        int[][] heightMap = {{1,4,3,1,3,2},{3,2,1,3,2,4},{2,3,3,2,3,1}};
        int[][] heightMap = {{12,13,1,12},{13,4,13,12},{13,8,10,12},{12,13,12,12},{13,13,13,13}};
        for (int[] e: heightMap){
            for (int f: e)
                System.out.print(f+ " ");
            System.out.println();
        }
        System.out.println(trap(heightMap));
    }

    private static int trap(int[][] heightMap) {
        int rows = heightMap.length;
        int columns = heightMap[0].length;
        int sum = 0;

        for (int i = 0; i < rows; i++) {
            int[] leftH = new int[columns];
            leftH[0] = 0;
            int[] rightH = new int[columns];
            rightH[columns-1] = 0;
            for (int k = 1; k < columns ; k++) {
                leftH[k]=Math.max(heightMap[i][k-1],leftH[k-1]);
            }
            for (int l = columns-2; l >= 0 ; l--) {
                rightH[l]=Math.max(heightMap[i][l+1],rightH[l+1]);
            }
            for (int j = 0; j < columns; j++) {
                int[] upH = new int[rows];
                upH[0] = 0;
                int[] downH = new int[rows];
                downH[rows-1] = 0;
                for (int k = 1; k < rows ; k++) {
                    upH[k]=Math.max(heightMap[k-1][j],upH[k-1]);
                }
                for (int l = rows-2; l >= 0 ; l--) {
                    downH[l]=Math.max(heightMap[l+1][j],downH[l+1]);
                }

                int temp = Math.min(Math.min(leftH[j],rightH[j]),Math.min(upH[i],downH[i])) - heightMap[i][j];
                int toadd = Math.max(temp,0);
                System.out.println("Adding "+toadd+ " to sum at index "+ i+","+j+" with value "+ heightMap[i][j]);
                sum += Math.max(temp,0);

            }
        }
        return sum;
    }
}
