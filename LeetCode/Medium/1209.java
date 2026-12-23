// 1209. Remove All Adjacent Duplicates in String II

// You are given a string s and an integer k, a k duplicate removal consists of choosing k adjacent and equal letters from s and removing them, causing the left and the right side of the deleted substring to concatenate together.

// We repeatedly make k duplicate removals on s until we no longer can.

// Return the final string after all such duplicate removals have been made. It is guaranteed that the answer is unique.

// Example 1:
// Input:
// String s = "abcd";
// int k = 2;
// Output: "abcd"
// Explanation: There's nothing to delete.

// Example 2:
// Input:
// String s = "deeedbbcccbdaa";
// int k = 3;
// Output: "aa"
// Explanation: 
// First delete "eee" and "ccc", get "ddbbbdaa"
// Then delete "bbb", get "dddaa"
// Finally delete "ddd", get "aa"

// Example 3:
// Input:
// String s = "pbbcggttciiippooaais";
// int k = 2;
// Output: "ps"
 

// Constraints:
// 1 <= s.length <= 105
// 2 <= k <= 104
// s only contains lowercase English letters.

class Solution {
    public String removeDuplicates(String s, int k) {
        Deque<int[]> st = new ArrayDeque<>();

        for(char c : s.toCharArray()) {
            if(!st.isEmpty() && st.peek()[0] == c) {
                st.peek()[1] += 1;
                if(st.peek()[1] == k) {
                    st.pop();
                }
            } else {
                st.push(new int[]{c, 1});
            }
        }

        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()) {
            int[] pair = st.pollLast();
            for(int i = 0; i < pair[1]; i++) {
                sb.append((char)pair[0]);
            }
        }

        return sb.toString();
    }
}