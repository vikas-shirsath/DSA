// 1961. Check If String Is a Prefix of Array

// Given a string s and an array of strings words, determine whether s is a prefix string of words.

// A string s is a prefix string of words if s can be made by concatenating the first k strings in words for some positive k no larger than words.length.

// Return true if s is a prefix string of words, or false otherwise.

// String s = "iloveleetcode";
// String[] words = new String[]{"i", "love", "leetcode", "apples"};

// Output: true
// Explanation:
// s can be made by concatenating "i", "love", and "leetcode" together.

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        //StringBuilder sb = new StringBuilder();

        // for(String word : words){
        //     sb.append(word);
        //     if(sb.length() == s.length()){
        //         return sb.toString().equals(s);
        //     }

        //     if(sb.length() > s.length()) return false;
        // }

        // return false;


        int i = 0;

        for(String word : words){
            if(!s.startsWith(word, i)) return false;

            i += word.length();
            if(i == s.length()) return true;
        }

        return false;
    }
}