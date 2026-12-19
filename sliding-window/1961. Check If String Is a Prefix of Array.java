/*********************************************** JAVA **************************************************/

// Optimal Solution - Solve LeetCode 1961 Check If String Is a Prefix of Array
/* "I iterate through the words array and concatenate each word sequentially. After every concatenation, 
    I check whether the resulting string equals the target string. If its length exceeds the target length, 
    I terminate early because no further concatenation can produce a match." */

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String full = "";
        // Concatenate words one by one
        for (String word : words) {
            full += word;
            // Check if concatenated string matches s
            if (full.equals(s)) {
                return true;
            }
            // If length exceeds s, it cannot be a prefix
            if (full.length() > s.length()) {
                return false;
            }
        }
        return false;
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(n).
