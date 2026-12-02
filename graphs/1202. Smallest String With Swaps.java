/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Smallest String With Swaps using BFS to identify connected components and sorting to construct the lexicographically smallest string.
/* "I model the allowed swaps as an undirected graph. Since any two indices within the same connected component can exchange characters through a sequence of swaps, 
    I use BFS to identify components. I then sort the component's indices and characters independently and assign the smallest characters to the smallest indices." */

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        // Build an adjacency list to represent the graph.
        List<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++)
            graph[i] = new ArrayList<>();
        // Add undirected edges between swappable indices.
        for (List<Integer> edge : pairs) {
            int u = edge.get(0);
            int v = edge.get(1);z
            graph[u].add(v);
            graph[v].add(u);
        }
        boolean[] vis = new boolean[n];
        // Initialize with the original string so setCharAt() works.
        StringBuilder res = new StringBuilder(s);
        for (int i = 0; i < n; i++) {
            if (vis[i]) continue;
            List<Integer> idx = new ArrayList<>();
            List<Character> chars = new ArrayList<>();
            Deque<Integer> q = new ArrayDeque<>();
            q.add(i);
            vis[i] = true;
            // BFS to find all indices in the current connected component.
            while (!q.isEmpty()) {
                int curr = q.poll();
                idx.add(curr);
                chars.add(s.charAt(curr));
                for (int ngr : graph[curr]) {
                    if (!vis[ngr]) {
                        vis[ngr] = true;
                        q.add(ngr);
                    }
                }
            }
            // Sort indices in ascending order.
            Collections.sort(idx);
            // Sort characters in ascending alphabetical order.
            Collections.sort(chars);
            // Assign the smallest characters to the smallest indices.
            for (int j = 0; j < idx.size(); j++) {
                res.setCharAt(idx.get(j), chars.get(j));
            }
        }
        return res.toString();
    }
}

// Time Complexity :- O(N + P + N log N).
// Space Complexity :- O(N + P).
