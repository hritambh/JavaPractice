package DSA.LeetCode_Daily;

public class _11_ContainerWithMostWater {
    public static void main(String[] args) {
        int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(height));
    }

    private static int maxArea(int[] height) {
        int n = height.length;
        int[] lHeight = new int[n]; lHeight[0] = height[0];
        int[] rHeight = new int[n]; rHeight[n-1] = height[n-1];
        for (int i = 1; i < n; i++) {
            lHeight[i] = Math.max(lHeight[i-1],height[i]);
        }
        for (int i = n-2; i >=0; i--) {
            rHeight[i] = Math.max(rHeight[i+1],height[i]);
        }
        System.out.println();
        int left =0;
        int right=n-1;
        int max =Integer.MIN_VALUE;
        while(left<right){
            int tempMmax = Math.min(left,right)*(right-left);
            if (tempMmax>max)
                right--;
            else
                left++;
        }
        return 0;

    }
}
