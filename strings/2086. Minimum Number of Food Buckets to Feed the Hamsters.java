/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Minimum Buckets for Hamsters using a greedy strategy with O(n) time and O(1) auxiliary space.
/* "I use a greedy strategy. For each hamster, I first try to place a bucket on its right because that placement may serve the next hamster as well. 
    If the right side is unavailable, I try the left. If neither side is available, the configuration is impossible." */

class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int i = 0;
        int count = 0;
        while (i < n) {
            // If the current position contains a hamster
            if (hamsters.charAt(i) == 'H') {
                // Prefer placing a bucket on the right
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    count++;
                    // Skip the next two positions because
                    // the current hamster and the next hamster
                    // can be served by this bucket
                    i += 3;
                    // Otherwise, try placing a bucket on the left
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    count++;
                    i++;
                    // Neither side has an available position
                } else {
                    return -1;
                }
            } else {
                // Move forward if the current position is empty
                i++;
            }
        }
        return count;
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(1).
