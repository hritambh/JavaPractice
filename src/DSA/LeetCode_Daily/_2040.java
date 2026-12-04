package DSA.LeetCode_Daily;

import java.util.ArrayList;
import java.util.Arrays;

public class _2040 {
    public static void main(String[] args) {
        int[] nums1 = {-100000,100000};
        int[] nums2 = {-100000,100000};
        long k = 3;
        System.out.println(kthSmallestProduct(nums1,nums2,k));
    }

    private static long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
        int p1 =0;
        int p2 =0;


        return 2;
    }

//    private static long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
//        ArrayList<Long> computed = new ArrayList<>();
//        for (int i = 0; i < nums1.length; i++) {
//            for (int j = 0; j < nums2.length; j++) {
//                computed.add(((long) nums1[i] *nums2[j]));
//            }
//        }
//        computed.sort(null);
//        System.out.println();
//
//        return computed.get((int) (k-1));
//    }
}
