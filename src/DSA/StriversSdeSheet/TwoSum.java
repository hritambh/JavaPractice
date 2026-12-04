package DSA.StriversSdeSheet;

import java.util.HashMap;

public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> visisted = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int temp = target-nums[i];
            if (visisted.containsKey(temp))
                return new int[]{visisted.get(temp),i};
            visisted.put(nums[i],i);
        }
        return new int[]{0,1};
    }

    public static void main(String[] args) {
        int[] nums = {2,7,11,15,36,41};
        int target = 43;
        int[] result = twoSum(nums,target);
        for(int i: result)
            System.out.print(i+" ");
    }
}
