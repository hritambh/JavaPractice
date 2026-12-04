package Blind75;

public class LongestPalindromicSubString {
    public static void main(String[] args) {
        String s = "babad";
        System.out.println(checkLongestPalindrome(s));
    }

    private static String checkLongestPalindrome(String s) {
        int left = 0;
        int right =0;
        String ress = "";
        while(left<=right && right<s.length()){
            String temp;
            if (right!=s.length()-1)
                temp= s.substring(left,right+1);
            else
                temp= s.substring(left);
            if (isPalindrome(temp)){
                ress = right-left+1 > ress.length() ? s.substring(left,right+1):ress;
                System.out.println("===========> "+ress);
            }
            right++;
            if (right==s.length()){
                left++;
                right=left;
            }

        }
        return ress;
    }

    private static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length()-1;
        while (left <= right){
            if (s.charAt(left)!= s.charAt(right)){
                System.out.println("String "+ s + " NOT found to be palindrome" );
                return false;
            }
            left++;
            right--;
        }
        System.out.println("String "+ s + " found to be palindrome" );
        return true;
    }
}
