package Blind75;

import java.util.*;

public class WordBreak {
    public static void main(String[] args) {
//        String s = "aaaaaaa";
//        List<String> wordDict = new ArrayList<>(Arrays.asList("aaaa", "aaa"));
//        List<String> wordDict = new ArrayList<>(Arrays.asList("i", "like", "gfg"));
//        List<String> wordDict = new ArrayList<>(Arrays.asList("cats","dog","sand","and","cat","og"));
        List<String> wordDict = new ArrayList<>(Arrays.asList("a","aa","aaa","aaaa","aaaaa","aaaaaa","aaaaaaa","aaaaaaaa","aaaaaaaaa","aaaaaaaaaa"));
        System.out.println(wordBreak("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaab",wordDict));

    }

    private static boolean wordBreak(String s, List<String> wordDict) {
//        System.out.println(s.substring(0,7));
//        System.out.println("Length of string i: "+s.length());
        System.out.println("String revieved: "+s);
        if (s.length()==0)
            return true;

        for (int i = 1; i <= s.length(); i++) {
            String temp = s.substring(0,i);
//            System.out.println("Substring is : "+ temp);
            boolean valid  = wordDict.contains(temp) && wordBreak(s.substring(i),wordDict);
            if (valid){
            System.out.println("Found in dictionary "+" ::: New recursive string is :: "+ s.substring(i));
                return true;
            }
        }
        return false;
    }

//    private static boolean wordBreak(String s, List<String> wordDict) {
//        StringBuilder sb = new StringBuilder();
//
//        for (int i = 0; i < s.length(); i++) {
//            sb.append(s.charAt(i));
//            if (wordDict.contains(sb.toString())){
//                sb =new StringBuilder();
//            }
//        }
//
//        return sb.isEmpty();
//    }
}
