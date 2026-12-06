/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Valid Arrangement of Pairs using Hierholzer's Algorithm, directed graph degree analysis, and DFS postorder traversal in O(V + E) time.
/* "I model each pair as a directed edge and calculate the in-degree and out-degree of every node. I identify the Eulerian path's starting node using the degree difference, 
    then apply Hierholzer's algorithm using DFS. Each edge is removed exactly once, and nodes are added in postorder. Reversing the resulting path gives the valid arrangement." */

class Solution {
    // Adjacency list to represent the directed graph.
    private Map<Integer, List<Integer>> adj = new HashMap<>();
    // Stores the Eulerian path.
    private List<Integer> eulerPath = new ArrayList<>();
    // Recursive DFS to construct the Eulerian path.
    private void dfs(int node) {
        // Continue while the current node has unvisited outgoing edges.
        while (adj.containsKey(node) && !adj.get(node).isEmpty()) {
            // Remove an edge after selecting it so it is not visited again.
            int nextNode = adj.get(node).remove(adj.get(node).size() - 1);
            // Explore the next node recursively.
            dfs(nextNode);
        }
        // Add the node after processing all its outgoing edges.
        // This is postorder traversal.
        eulerPath.add(node);
    }
    public int[][] validArrangement(int[][] pairs) {
        // Step 1: Build the adjacency list and calculate in-degree/out-degree.
        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();
        for (int[] edge : pairs) {
            int u = edge[0];
            int v = edge[1];
            // Add the directed edge u -> v.
            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            // Increment the out-degree of u.
            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            // Increment the in-degree of v.
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }
        // Step 2: Find the starting node of the Eulerian path.
        int startNode = pairs[0][0];
        for (int node : adj.keySet()) {
            // For an Eulerian path, the starting node has
            // out-degree exactly one greater than in-degree.
            if (outdegree.getOrDefault(node, 0)- indegree.getOrDefault(node, 0) == 1) {
                startNode = node;
                break;
            }
        }
        // Step 3: Perform DFS to construct the Eulerian path.
        dfs(startNode);
        // Reverse the path because nodes are added in postorder.
        Collections.reverse(eulerPath);
        // Step 4: Convert consecutive nodes into directed edges.
        int[][] result = new int[eulerPath.size() - 1][2];
        for (int i = 0; i < eulerPath.size() - 1; i++) {
            result[i][0] = eulerPath.get(i);
            result[i][1] = eulerPath.get(i + 1);
        }
        return result;
    }
}

// Time Complexity :- O(V + E).
// Space Complexity :- O(V + E).
