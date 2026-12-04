package Blind75;

import java.util.HashSet;

public class LongestConsecutiveSubseq {
    public static void main(String[] args) {
        int[] nums = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
//        System.out.println("nhjedfsjd");
        System.out.println(findLCS(nums));
    }

    private static int findLCS(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        int res = 0;
        for (int num: nums){
            hs.add(num);
        }
        for (int num:hs){
            if (hs.contains(num-1))
                continue;
            int curLong = 1;
            while (hs.contains(num+1)){
                curLong+=1;
                num++;
            }
            res = Math.max(res,curLong);
        }




//        for (int num: nums){
////            System.out.println("Checking for num " + num );
//            int temp = 1;
//            while (hs.contains(num+1)){
//                temp+=1;
//                num++;
//            }
////            System.out.println("Temp is "+ temp);
//
//            res = Math.max(res,temp);
//        }
        return res;
    }
}
