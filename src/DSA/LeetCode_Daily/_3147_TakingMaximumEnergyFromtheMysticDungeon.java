package DSA.LeetCode_Daily;

public class _3147_TakingMaximumEnergyFromtheMysticDungeon {
    public static void main(String[] args) {
        int[] energy= {5,2,-10,-5,1};
        int k = 3;
        System.out.println(maxEnergy(energy,k));
    }

    private static int maxEnergy(int[] energy, int k) {
        int result = Integer.MIN_VALUE;
        int l = energy.length;
        int[] dp =new int[l];
        for (int i = l - 1; i >= 0; i--) {
            dp[i] = energy[i] + (i + k < l ? dp[i + k] : 0);
            result = Math.max(result, dp[i]);
        }
        return result;
    }
}
