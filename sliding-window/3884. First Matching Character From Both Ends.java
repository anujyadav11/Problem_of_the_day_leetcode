/*********************************************** JAVA **************************************************/

// Optimal Solution - Implemented symmetric character comparison to find the first matching mirrored index in a string using O(n) time and O(1) space.
/* "I compare characters at symmetric positions, starting from both ends and moving towards the center. I return the first index where both characters match. If no matching pair exists, I return -1." */

class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        // Check characters from both ends, moving towards the center.
        for (int i = 0; i <= n / 2; i++) {
            // Compare the character at index i with its mirrored position.
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                // Return the first matching index.
                return i;
            }
        }
        // No matching mirrored pair was found.
        return -1;
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(1).
