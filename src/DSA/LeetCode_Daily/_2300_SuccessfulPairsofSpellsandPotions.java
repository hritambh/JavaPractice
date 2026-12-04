package DSA.LeetCode_Daily;

public class _2300_SuccessfulPairsofSpellsandPotions {
    public static void main(String[] args) {
        int[] spells = {5,1,3};
        int[] potions = {1,2,3,4,5};
        int success = 7;
        int[] res = successfulPairs(spells,potions,success);
        for (int i:res)
            System.out.print(i+ " ");
    }

    private static int[] successfulPairs(int[] spells, int[] potions, int success) {
        int[] res = new int[spells.length];
        for (int i = 0; i < spells.length; i++) {
            int count = 0;
            for (int j = 0; j < potions.length; j++) {
                if (spells[i]*potions[j]>=success) count++;
            }
            res[i] = count;
        }
        return res;
    }
}
