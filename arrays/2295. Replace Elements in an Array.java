/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Replace Elements in an Array using HashMap-based index tracking with O(n + k) time complexity.
/* "I use a HashMap to maintain the current index of every array element. For each replacement operation, I retrieve the old value's index in O(1) average time, 
    update the array, remove the old mapping, and insert the new mapping. This avoids repeatedly searching the array." */

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        // Store each number and its current index
        Map<Integer, Integer> map = new HashMap<>();
        // Build the initial number-to-index mapping
        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }
        // Process all replacement operations
        for (int[] ops : operations) {
            int oldVal = ops[0];
            int newVal = ops[1];
            // Find the current index of the old value
            int idx = map.get(oldVal);
            // Replace the old value with the new value
            nums[idx] = newVal;
            // Remove the old mapping
            map.remove(oldVal);
            // Store the new value with the same index
            map.put(newVal, idx);
        }
        // Return the modified array
        return nums;
    }
}

// Time Complexity :- O(n + k).
// Space Complexity :- O(n).
