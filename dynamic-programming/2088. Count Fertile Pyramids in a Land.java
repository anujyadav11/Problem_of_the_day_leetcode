/*********************************************** JAVA **************************************************/

// Optimal Solution - Optimized LeetCode 2088 using rolling-array DP, reducing auxiliary space from O(m × n) to O(n) while maintaining O(m × n) time.
/* "I optimized the pyramid-counting DP using rolling arrays. Instead of storing the entire DP matrix, I maintain only the previous and current rows. 
    Each cell's DP state depends on three neighboring cells in the previous row. I run the same computation on the original and vertically reversed grid to count both pyramid orientations." */

class Solution {
    public int countPyramids(int[][] grid) {
        // Create a shallow copy of the grid's row references.
        int[][] flipped = grid.clone();
        // Reverse the row order to count pyramids in the opposite direction.
        Collections.reverse(Arrays.asList(flipped));
        // Count pyramids in both orientations.
        return count(grid) + count(flipped);
    }
    private int count(int[][] G) {
        int n = G[0].length, ans = 0;
        // prv stores DP values from the previous row.
        // cur stores DP values for the current row.
        int[] prv = new int[n], cur = new int[n];
        for (int[] row : G) {
            // Boundary columns cannot form a pyramid.
            cur[0] = row[0];
            cur[n - 1] = row[n - 1];
            for (int c = 1; c < n - 1; c++) {
                // Find the minimum DP value among three cells above.
                int above = Math.min(
                    prv[c],
                    Math.min(prv[c - 1], prv[c + 1])
                );
                // Calculate the current DP value.
                cur[c] = row[c] * (above + 1);
                // Count all additional pyramid levels.
                ans += row[c] * above;
            }
            // Swap arrays instead of allocating a new array per row.
            int[] tmp = prv;
            prv = cur;
            cur = tmp;
        }
        return ans;
    }
}

// Time Complexity :- O(m * n).
// Space Complexity :- O(n).
