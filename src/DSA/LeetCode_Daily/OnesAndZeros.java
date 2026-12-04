package DSA.LeetCode_Daily;

public class OnesAndZeros {
    public static void main(String[] args) {
        String[] strs = {"10","0001","111001","1","0"};
        int m = 5;
        int n = 3;
        System.out.println(findMaxForm(strs,m,n));
    }
    public static int findMaxForm(String[] strs, int m, int n) {
        int count =0;
        for (String s : strs) {
            int zeros = 0 ;
            int ones = 0 ;
            for (int i = 0; i < s.length(); i++) {
                if (zeros<=m && ones<=n){
                    if (s.charAt(i)=='0')
                        zeros++;
                    else if (s.charAt(i)=='1') {
                        ones++;
                    }
                }else {
                    break;
                }
            }
            if (zeros<=m && ones<=n)
                count++;
        }
        return count;
    }
}
