/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Match Substring After Replacement using HashMap, HashSet, and substring matching with early termination.
/* "I first build a character mapping using a HashMap of sets, where each source character maps to all allowed replacement characters. 
    Then I check every possible starting position in the main string. Each character must either match directly or have an allowed replacement. If all characters match at any position, I return true." */

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length();
        int n = sub.length();
        // Store allowed replacements:
        // from character -> set of characters it can be replaced with
        Map<Character, Set<Character>> map = new HashMap<>();
        for (char[] mapping : mappings) {
            char from = mapping[0];
            char to = mapping[1];
            // Create a set if the character is not already present
            // and add the allowed replacement
            map.computeIfAbsent(from, k -> new HashSet<>()).add(to);
        }
        // Try matching sub at every possible starting position in s
        for (int i = 0; i <= m - n; i++) {
            boolean found = true;
            // Compare each character of the current substring with sub
            for (int j = 0; j < n; j++) {
                char c1 = sub.charAt(j);
                char c2 = s.charAt(i + j);
                // Characters must either match directly
                // or have an allowed replacement mapping
                if (c1 != c2 && !map.getOrDefault(c1, Collections.emptySet()).contains(c2)) {
                    found = false;
                    break;
                }
            }
            // All characters matched successfully
            if (found) {
                return true;
            }
        }
        return false;
    }
}

// Time Complexity :- O(k + (m-n+1) * n).
// Space Complexity :- O(k).
