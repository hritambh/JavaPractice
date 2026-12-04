package DSA.LeetCode_Daily;

public class _498DiagonalTraverse {
    public static void main(String[] args) {
        int[][] mat = {{1,2,3},{4,5,6},{7,8,9}};
        int[] res = findDiagonalOrder(mat);
        for (int i: res)
            System.out.print(i+ " ");
    }

    private static int[] findDiagonalOrder(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int[] res = new int[rows*cols];

        int i = 0;
        int j = 0;
        int idx = 0;

        while (i<rows && j< cols){
//            System.out.println("Adding value " + mat[i][j] +" for index " + i +","+ j);
            res[idx] = mat[i][j];


            if (i==0 && j==0){
                j++;
            }else if ((i+j)%2==0){
                if (j==0){
                    i--;
                    j++;
                }else if (j==cols-1){
                    i++;
                } else if (i==0){
                    j++;
                }else {
                    i--;
                    j++;
                }
            }else {
                if (i==0){
                    i++;
                    j--;
                } else if (i==rows-1) {
                    j++;
                } else if (j==0) {
                    i++;
                }else {
                    i++;
                    j--;
                }
            }
            idx++;
        }

        return res;
    }
}
