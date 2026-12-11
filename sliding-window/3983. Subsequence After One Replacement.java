/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Make String a Subsequence Using Cyclic Increments using greedy two-pointer matching in O(n) time and O(1) auxiliary space.
/* "I use two pointers to traverse the source and target strings. For each source character, I check whether it matches the current target character directly or after one cyclic increment. 
    If either condition holds, I advance the target pointer. Otherwise, I skip the source character. If all target characters are matched, the subsequence exists." */

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        // Check the lengths of the source and target strings
        if (n > m) {
            return false;
        }
        int a = 0;
        int b = 0;
        // Iterate through the target string
        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);
            // Update pointer b based on pointer a and character matching
            b = Math.max(a + 1, b < n && ch == s.charAt(b) ? b + 1 : b);
            // Move pointer a when the current target character
            // matches the current source character
            if (a < n && ch == s.charAt(a)) {
                a++;
            }
        }
        return b >= n;
    }
}

// Time Complexity :- O(n + m).
// Space Complexity :- O(1).
