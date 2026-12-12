/*********************************************** JAVA **************************************************/

// Optimal Solution - Found the two largest absolute values using a greedy single-pass approach with O(n) time and O(1) auxiliary space.
/* "I used a greedy single-pass approach to find the two largest absolute values. I maintain two variables representing the maximum and second maximum. 
    Whenever I encounter a larger absolute value, I update both variables accordingly. This avoids sorting and achieves linear time complexity with constant auxiliary space." */

class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        // Store the two largest absolute values
        int maxEl = Integer.MIN_VALUE;
        int secEl = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            // If current absolute value is greater than the largest
            if (Math.abs(nums[i]) > maxEl) {
                secEl = maxEl;
                maxEl = Math.abs(nums[i]);
            // Otherwise, check whether it is the second largest
            } else if (Math.abs(nums[i]) > secEl) {
                secEl = Math.abs(nums[i]);
            }
        }
        // Multiply the two largest absolute values by 100000
        return (long) maxEl * secEl * 100000;
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(1).
