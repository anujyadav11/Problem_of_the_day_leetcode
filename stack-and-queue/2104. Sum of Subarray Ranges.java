/*********************************************** JAVA **************************************************/

// Brute Force Solution - Solve LeetCode 2104 Sum of Subarray Ranges using nested loops
/* "I use a brute-force approach with two nested loops. For each starting index, I expand the subarray and continuously maintain its minimum and maximum values. 
    For every expanded subarray, I calculate the difference between maximum and minimum and add it to the answer. This avoids recalculating the extrema from scratch." */

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for (int i = 0; i < n; i++) {
            int largest = nums[i];
            int smallest = nums[i];
            for (int j = i; j < n; j++) {
                // Update maximum and minimum
                largest = Math.max(largest, nums[j]);
                smallest = Math.min(smallest, nums[j]);
                // Add the current subarray range
                sum += (long) largest - smallest;
            }
        }
        return sum;
    }
}

// Time Complexity :- O(n^2).
// Space Complexity :- O(1).

/*********************************************** JAVA **************************************************/

// Optimal Solution - Using stack and left and right array for min and max values.
/*"I optimized the brute-force solution using monotonic stacks and the contribution technique. Instead of enumerating every subarray, 
    I calculate how many subarrays consider each element as their maximum and minimum. I use previous and next greater/smaller boundaries to calculate these counts, 
    then subtract the total minimum contribution from the maximum contribution." */

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long maxSum = sumOfMax(nums, n);
        long minSum = sumOfMin(nums, n);
        return maxSum - minSum;
    }
    private long sumOfMax(int[] nums, int n) {
        int[] left = new int[n];
        int[] right = new int[n];
        Stack<Integer> st = new Stack<>();
        // Previous Greater Element
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] <= nums[i]) {
                st.pop();
            }
            left[i] = st.isEmpty() ? i + 1 : i - st.peek();
            st.push(i);
        }
        st.clear();
        // Next Greater Element or Equal
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] < nums[i]) {
                st.pop();
            }
            right[i] = st.isEmpty() ? n - i : st.peek() - i;
            st.push(i);
        }
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (long) nums[i] * left[i] * right[i];
        }
        return sum;
    }
    private long sumOfMin(int[] nums, int n) {
        int[] left = new int[n];
        int[] right = new int[n];
        Stack<Integer> st = new Stack<>();
        // Previous Smaller Element
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] >= nums[i]) {
                st.pop();
            }
            left[i] = st.isEmpty() ? i + 1 : i - st.peek();
            st.push(i);
        }
        st.clear();
        // Next Smaller Element or Equal
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] > nums[i]) {
                st.pop();
            }
            right[i] = st.isEmpty() ? n - i : st.peek() - i;
            st.push(i);
        }
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (long) nums[i] * left[i] * right[i];
        }
        return sum;
    }
}

// Time Complexity :- O().
// Space Complexity :- O().
