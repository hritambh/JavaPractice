package DSA.LeetCode_Daily;

// Given two arrays nums1 and nums2.
//
// Return the maximum dot product between non-empty subsequences of nums1 and nums2 with the same length.
//
// A subsequence of a array is a new array which is formed from the original array by deleting some (can be none) of the
// characters without disturbing the relative positions of the remaining characters. (ie, [2,3,5] is a subsequence of
// [1,2,3,4,5] while [1,5,3] is not).
//
// Example 1:
//
// Input: nums1 = [2,1,-2,5], nums2 = [3,0,-6]
// Output: 18
// Explanation: Take subsequence [2,-2] from nums1 and subsequence [3,-6] from nums2.
// Their dot product is ( 2*3 + (-2)*(-6) ) = 18


// [2,1,-2,5] || [3,0,-6]

public class _1458 {
    public static void main(String[] args) {
        int[] nums1 = {2,1,-2,5};
        int[] nums2 = {3,0,-6};
        System.out.println(maxDotProduct(nums1,nums2));
    }

    private static int maxDotProduct(int[] nums1, int[] nums2) {
        int res =0;
        for (int i = 0; i < nums1.length; i++) {
            int pdt = 0;
            for (int j = 0; j < nums2.length; j++) {
                pdt = Math.max(nums1[i] * nums2[j], pdt);
                System.out.println(nums1[i]+ " , "+ nums2[j] + " = " + nums1[i]*nums2[j]+ " and pdt is "+ pdt);
            }
            res = Math.max(res + pdt, res);
            System.out.println("Res is "+ res);
        }
        return 0;
    }
}
