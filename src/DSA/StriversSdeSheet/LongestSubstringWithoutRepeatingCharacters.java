package DSA.StriversSdeSheet;
import java.util.HashMap;
import java.util.HashSet;

/*
pwwexwtt
HashMap longestUniq

start from 0,0
add s@0 --> r++
*/


public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        String str = "pwwexwtt";
        int res = lengthOfLongestSubstring(str);
        System.out.println(res);
    }

    public static int lengthOfLongestSubstring(String s) {
        HashSet<Character> longestUnique = new HashSet<>();
        int l = 0;
        int r = 0;
        while (l<r){
            if (longestUnique.contains(s.charAt(r))){

            }else {
                r++;
            }

            l++;
            r++;
        }
        return 0;
    }
}
