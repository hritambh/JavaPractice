package DSA.LeetCode_Daily;

class _2311 {
    public static int longestSubsequence(String s, int k) {
        StringBuilder sb = new StringBuilder(s);
        int count =0;
        for (int i = s.length()-1; i >= 0; i--) {
            if (s.charAt(i)=='1'){
                if (binaryVal(sb.substring(i))>k){
                    continue;
                }else {
                    count++;
                }
            }else
                count++;
        }
        return count;
    }

    private static Long binaryVal(String sb) {
        return Long.parseLong(sb,2);
    }

    public static void main(String[] args) {
        String s  = "111100010000011101001110001111000000001011101111111110111000011111011000010101110100110110001111001001011001010011010000011111101001101000000101101001110110000111101011000101";
        int k = 11713332;
        System.out.println(s);
    }
}