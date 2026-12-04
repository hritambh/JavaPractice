package Blind75;

import java.util.HashSet;

public class Anagrams {
    public static void main(String[] args) {
        String s1 = "liSten";
        String s2 = "Silent";
        System.out.println(isAnagram(s1,s2));
    }

    private static boolean isAnagram(String s1, String s2) {
        HashSet<Character> hs1 = new HashSet<>();
        HashSet<Character> hs2 = new HashSet<>();

        if (s1.length()!= s2.length())
            return false;

        for (int i = 0; i < s1.length(); i++) {
            hs1.add(s1.charAt(i));
            hs2.add(s2.charAt(i));
        }

        if (hs1.equals(hs2))
            return  true;
        else
            return false;
    }
}
