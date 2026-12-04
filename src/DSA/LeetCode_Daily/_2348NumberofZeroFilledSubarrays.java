package DSA.LeetCode_Daily;

public class _2348NumberofZeroFilledSubarrays {
    public static void main(String[] args) {
        System.out.println("hello");
        int[][] dim = {{9,3},{8,6}};
        System.out.println(solveSome(dim));
    }

    private static int solveSome(int[][] dimensions) {

//        [[2,6],[5,1],[3,10],[8,4]]


        int dia = Integer.MIN_VALUE;
        int res =0;
        for (int[] dim: dimensions ){
            double diagonal = Math.sqrt(Math.pow(dim[0],2)+Math.pow(dim[1],2));
            int area = dim[0]*dim[1];
            res = (diagonal > dia) ? area : res;
        }
        return res;
    }
}
