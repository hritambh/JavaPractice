package DSA.LeetCode_Daily;

//Input: word = "abbcccc"
//
//Output: 5
//
//Explanation:
//
//The possible strings are: "abbcccc", "abbccc", "abbcc", "abbc", and "abcccc".


public class _3330 {
    public static void main(String[] args) {
        String s = "abbcccc";
//        System.out.println(possibleStringCount("abbcccc"));
//        System.out.println(possibleStringCount("abcd"));
        System.out.println(possibleStringCount("aaaa"));  // aaaa, aaa,aa,a
    }

    private static int possibleStringCount(String s){
        int count = 1;
        int n = s.length()-1;
        for (int i = n; i > 0; i--) {
            if (s.charAt(i-1)==s.charAt(i))
                count++;
        }

        return count;
    }
}
