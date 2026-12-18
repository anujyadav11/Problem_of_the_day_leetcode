/*********************************************** JAVA **************************************************/

// Optimal Solution - Solve minimum cost partitioning using prefix sums and bottom-up DP
/* "I used bottom-up dynamic programming with prefix sums. I precomputed prefix sums for both arrays so that segment contributions could be calculated in constant time. 
    Then, for each prefix, I tried every possible previous partition point and selected the minimum cost." */

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        // Prefix sum of nums
        long[] s = new long[n + 1];
        // Prefix sum of cost
        long[] c = new long[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }
        // DP array: minimum cost to process first i elements
        long[] f = new long[n + 1];
        Arrays.fill(f, Long.MAX_VALUE);
        // Base case: zero elements require zero cost
        f[0] = 0;
        for (int i = 1; i <= n; ++i) {
            // Try every possible previous partition point
            for (int j = 0; j < i; ++j) {
                long val = f[j] + s[i] * (c[i] - c[j]) + (long) k * (c[n] - c[j]);
                // Keep the minimum cost
                f[i] = Math.min(f[i], val);
            }
        }
        return f[n];
    }
}

// Time Complexity :- O(n^2).
// Space Complexity :- O(n).
