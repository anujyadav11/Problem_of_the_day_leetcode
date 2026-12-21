/*********************************************** JAVA **************************************************/

// Optimal Solution - I have not solved this question; this is from the LeetCode editorial.

class Solution {
    private String a, b;
    private int n, m;
    private byte[] memo;
    public boolean possiblyEquals(String s1, String s2) {
        a = s1;
        b = s2;
        n = a.length();
        m = b.length();
        // Memoization array
        memo = new byte[(n + 1) * (m + 1) * 2000];
        return dfs(0, 0, 0);
    }
    private boolean dfs(int i, int j, int d) {
        // Both strings are completely processed
        // They must have the same number of unmatched characters
        if (i == n && j == m) return d == 0;
        // Convert 3D state (i, j, d) into a 1D index
        int idx = (i * (m + 1) + j) * 2000 + d + 1000;
        // Return previously calculated result
        if (memo[idx] != 0) return memo[idx] == 1;
        boolean res = false;
        if (d == 0) {
            // Expand numeric characters from string A
            if (i < n && Character.isDigit(a.charAt(i))) {
                res = expandA(i, j, d);
            }
            // Expand numeric characters from string B
            else if (j < m && Character.isDigit(b.charAt(j))) {
                res = expandB(i, j, d);
            }
            // Both characters must match
            else if (i < n && j < m && a.charAt(i) == b.charAt(j)) {
                res = dfs(i + 1, j + 1, 0);
            }
        } else if (d > 0) {
            // String A has more unmatched wildcard characters
            if (j < m) {
                if (Character.isDigit(b.charAt(j))) {
                    res = expandB(i, j, d);
                } else {
                    res = dfs(i, j + 1, d - 1);
                }
            }
        } else {
            // String B has more unmatched wildcard characters
            if (i < n) {
                if (Character.isDigit(a.charAt(i))) {
                    res = expandA(i, j, d);
                } else {
                    res = dfs(i + 1, j, d + 1);
                }
            }
        }
        // Store result: 1 = true, 2 = false
        memo[idx] = (byte) (res ? 1 : 2);
        return res;
    }
    private boolean expandA(int i, int j, int d) {
        int num = 0;
        // Consider numeric groups containing 1, 2, or 3 digits
        for (int k = i;
             k < n && k < i + 3 && Character.isDigit(a.charAt(k));
             k++) {
            num = num * 10 + (a.charAt(k) - '0');
            if (dfs(k + 1, j, d + num)) {
                return true;
            }
        }
        return false;
    }
    private boolean expandB(int i, int j, int d) {
        int num = 0; 
        // Consider numeric groups containing 1, 2, or 3 digits
        for (int k = j;
             k < m && k < j + 3 && Character.isDigit(b.charAt(k));
             k++) { 
            num = num * 10 + (b.charAt(k) - '0');
            if (dfs(i, k + 1, d - num)) {
                return true;
            }
        }
        return false;
    }
}

// Time Complexity :- O().
// Space Complexity :- O().
