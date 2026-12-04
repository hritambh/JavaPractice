package DSA.LeetCode_Daily;

public class _42_RainWater1 {
    public static void main(String[] args)
    {
        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trap(height));
    }

    static int trap(int[] height) {
        int n = height.length;
        int[] leftH = new int[n];
        leftH[0] = 0;
        int[] rightH = new int[n];
        rightH[n-1] = 0;
        for (int i = 1; i < n ; i++) {
            leftH[i]=Math.max(height[i-1],leftH[i-1]);
        }
        for (int i = n-2; i >= 0 ; i--) {
            rightH[i]=Math.max(height[i+1],rightH[i+1]);
        }
//        for (int i: leftH)
//            System.out.print(i + " ");
//        System.out.println();
//        for (int i: rightH)
//            System.out.print(i + " ");
//        System.out.println();

        int sum =0;
        for (int i = 0; i < n; i++) {
            int temp = Math.min(leftH[i],rightH[i])-height[i];
//            System.out.println("value of temp for index :: "+i+" :: is :: "+ temp );
            sum += Math.max(temp,0);
//            System.out.println("Sum :: "+sum );

        }

        return sum;
    }
}
