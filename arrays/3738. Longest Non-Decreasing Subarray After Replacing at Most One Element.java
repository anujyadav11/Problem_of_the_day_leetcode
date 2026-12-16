/*********************************************** JAVA **************************************************/

// Optimal Solution - Implemented an O(n) greedy solution to find the longest non-decreasing subarray with at most one element modification.
/* "I identify maximal non-decreasing segments using a single traversal. For each segment, I consider extending it by one element using the allowed modification. 
    I also check whether the previous and current segments can be merged by modifying their boundary element. This gives an O(n) time and O(1) auxiliary-space solution." */

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        // Length of the previous non-decreasing segment.
        int prevSub = 0;
        int i = 0;
        int res = 1;
        while (i < n) {
            int j = i;
            // Find the current non-decreasing segment.
            while (j + 1 < n && nums[j] <= nums[j + 1]) {
                j++;
            }
            int len = j - i + 1;
            // One modification can extend this segment by one element.
            res = Math.max(res, Math.min(len + 1, n));
            if (i >= 2) {
                // Check whether changing the previous segment's
                // last element can connect both segments.
                boolean changeLeft = (nums[i - 2] <= nums[i]);
                // Check whether changing the current segment's
                // first element can connect both segments.
                boolean changeRight = (i + 1 < n) && (nums[i - 1] <= nums[i + 1]);
                // If either modification connects the segments,
                // combine their lengths.
                if (changeLeft || changeRight) {
                    res = Math.max(res, prevSub + len);
                }
            }
            // Save the current segment's length.
            prevSub = len;
            // Move to the next segment.
            i = j + 1;
        }
        return res;
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(1).
