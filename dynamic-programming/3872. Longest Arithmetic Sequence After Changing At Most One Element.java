/*********************************************** JAVA **************************************************/

// Optimal Solution - Implemented an O(n) greedy approach to find the longest arithmetic subarray with at most one element modification.
/* "I use a greedy two-pass approach. First, I identify existing arithmetic segments and consider extending them by one element. Then 
    I examine each middle position to determine whether modifying that element can connect the arithmetic segments on either side. 
    I calculate the required common difference and count the extendable left and right portions." */


class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int result = 3; // Assumes n >= 4.
        int len = 2;
        // Part 1: Explore +1 cases in existing arithmetic subarrays.
        for (int i = 2; i < n; i++) {
            // Check whether the current element maintains
            // the same common difference.
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2])
                len++;
            else
                len = 2;
            // One modification can extend this arithmetic segment
            // by one element, but cannot exceed the array length.
            result = Math.max(result, Math.min(n, len + 1));
        }
        // Part 2: Explore merge cases.
        // Try modifying nums[i] to connect the left and right segments.
        for (int i = 1; i + 1 < n; i++) {
            // Calculate the common difference required
            // to connect nums[i - 1] and nums[i + 1].
            int gap = nums[i + 1] - nums[i - 1];
            // The difference must be divisible by 2
            // so that the replacement value is an integer.
            if (gap % 2 != 0)continue;
            int d = gap / 2;
            // If nums[i] already satisfies the required difference,
            // this is not a modification-based merge.
            if (nums[i] - nums[i - 1] == d)continue;
            // Count the arithmetic segment extending to the left.
            int left = 1;
            for (int j = i - 1; j >= 1 && nums[j] - nums[j - 1] == d; j--)
                left++;
            // Count the arithmetic segment extending to the right.
            int right = 1;
            for (int j = i + 1; j + 1 < n && nums[j + 1] - nums[j] == d; j++)
                right++;
            // Combine left segment + modified element + right segment.
            result = Math.max(result, left + 1 + right);
        }
        return result;
    }
}


// Time Complexity :- O(n).
// Space Complexity :- O(1).
