/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved LeetCode 1992 using matrix traversal to identify rectangular farmland groups and extract their boundary coordinates in O(m × n) time.
/* "I traverse the matrix row by row. Whenever I encounter an unvisited farmland cell, I treat it as the top-left corner of a rectangular group. 
    I scan right and down to determine its bottom-right corner, store the four coordinates, and mark the entire rectangle as visited. 
    Since each cell is processed only a constant number of times, the overall time complexity is O(n × m)." */

class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        List<int[]> res = new ArrayList<>();
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < m; col++) {
                if (land[row][col] == 1) {
                    // Store the top-left corner.
                    int startRow = row;
                    int startCol = col;
                    // Initially, bottom-right is the same cell.
                    int endRow = row;
                    int endCol = col;
                    // Find the rightmost column of the farmland.
                    while (endCol + 1 < m &&
                           land[startRow][endCol + 1] == 1) {
                        endCol++;
                    }
                    // Find the bottommost row of the farmland.
                    while (endRow + 1 < n &&
                           land[endRow + 1][startCol] == 1) {
                        endRow++;
                    }
                    // Store all four coordinates.
                    res.add(new int[]{startRow, startCol, endRow, endCol});
                    // Mark the entire farmland group as visited.
                    for (int i = startRow; i <= endRow; i++) {
                        for (int j = startCol; j <= endCol; j++) {
                            land[i][j] = 0;
                        }
                    }
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}


// Time Complexity :- O(m * n). every cell is processed.
// Space Complexity :- O(k). storing all four coordinates.
