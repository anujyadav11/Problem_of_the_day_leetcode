/*********************************************** JAVA **************************************************/

// Optimal Solution - Calculate total substring appeal in O(n) using character contribution counting and last occurrence tracking.
/* "I use a contribution-based approach instead of generating every substring. For each character, I track its previous occurrence using an array initialized to -1. 
    At index i, the current occurrence can be included in i - last[ch] possible starting positions and n - i possible ending positions. 
    Their product gives the number of substrings where this occurrence contributes a distinct character. I add this contribution to the answer and update the last occurrence. 
    This reduces the time complexity from O(n²) to O(n)." */

class Solution {
    public long appealSum(String s) {
        // Get the length of the string
        int n = s.length();
        // Store the last occurrence index of each character
        // Initially, no character has appeared, so initialize with -1
        int[] last = new int[26];
        Arrays.fill(last, -1);
        // Store the sum of appeals of all substrings
        long result = 0;
        // Traverse the string
        for (int i = 0; i < n; i++) {
            // Convert the current character into an array index (0-25)
            int ch = s.charAt(i) - 'a';
            // Number of possible starting positions where
            // the current character contributes to substring appeal
            long leftStart = i - last[ch];
            // Number of possible ending positions from the current index
            long rightEnd = n - i;
            // Count all substrings containing this character
            // for which this is its latest occurrence
            result += leftStart * rightEnd;
            // Update the last occurrence of the current character
            last[ch] = i;
        }
        // Return the total appeal of all substrings
        return result;
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(26).
