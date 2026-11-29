/*********************************************** JAVA **************************************************/

// Optimal Solution - Implemented DSU with path compression and union by rank, validating group restrictions before merging components.
/* "I use Disjoint Set Union to maintain friendship groups. For every request, I find the representatives of both people. If they already belong to the same group, the request is automatically accepted. 
    Otherwise, I check every restricted pair to ensure that merging these groups would not place restricted people in the same component. If no restriction is violated, 
    I merge the groups using union by rank and path compression. I store the acceptance result for each request." */

class Solution {
    // parent[i] stores the parent of node i in the DSU.
    int[] parent;
    // rank[i] stores the approximate height of the tree
    // rooted at node i. Used for Union by Rank.
    int[] rank;
    // Finds the representative (root) of the set containing x.
    int find(int x) {
        // If x is its own parent, it is the root.
        if (x == parent[x])
            return x;
        // Path Compression:
        // Directly connect x to the root to optimize future lookups.
        return parent[x] = find(parent[x]);
    }
    // Merges the sets containing x and y.
    void union(int x, int y) {
        // Find the representatives of both sets.
        int xParent = find(x);
        int yParent = find(y);
        // If both nodes already belong to the same set,
        // no union operation is necessary.
        if (xParent == yParent)
            return;
        // Union by Rank:
        // Attach the shorter tree under the taller tree.
        if (rank[xParent] > rank[yParent]) {
            parent[yParent] = xParent;
        } else if (rank[xParent] < rank[yParent]) {
            parent[xParent] = yParent;
        } else {
            // If both trees have equal rank,
            // attach one tree under the other.
            parent[xParent] = yParent;
            // Increase the rank of the new root.
            rank[yParent]++;
        }
    }
    public boolean[] friendRequests(int n,int[][] restrictions,int[][] requests) {
        // Initialize the DSU parent and rank arrays.
        parent = new int[n];
        rank = new int[n];
        // Initially, every person belongs to their own group.
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        // Stores whether each friendship request is accepted.
        boolean[] result = new boolean[requests.length];
        // Process friendship requests one by one.
        for (int i = 0; i < requests.length; i++) {
            // Extract the two people requesting friendship.
            int u = requests[i][0];
            int v = requests[i][1];
            // Find the current groups of both people.
            int rootU = find(u);
            int rootV = find(v);
            // Assume the friendship request is valid initially.
            boolean canBeFriends = true;
            // If both people already belong to the same group,
            // accepting their request cannot merge different groups.
            if (rootU != rootV) {
                // Check every restricted pair before merging groups.
                for (int[] restriction : restrictions) {
                    // Find the current groups of the restricted people.
                    int rootX = find(restriction[0]);
                    int rootY = find(restriction[1]);
                    // Reject the request if the restricted people
                    // would end up in the same group after this union.
                    //
                    // This happens when one restricted person belongs
                    // to U's group and the other belongs to V's group.
                    if ((rootX == rootU && rootY == rootV) ||
                        (rootX == rootV && rootY == rootU)) {
                        canBeFriends = false;
                        break;
                    }
                }
            }
            // If no restriction is violated, merge both groups.
            if (canBeFriends)
                union(u, v);
            // Store the result of the current friendship request.
            result[i] = canBeFriends;
        }
        // Return the acceptance/rejection result for every request.
        return result;
    }
}

// Time Complexity :- O(n + q × r × α(n)).
// Space Complexity :- O(n + q).
