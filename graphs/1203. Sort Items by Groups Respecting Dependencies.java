/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Sort Items by Groups using two-level topological sorting, Kahn's algorithm, and duplicate-edge prevention.
/* "I build separate dependency graphs for groups and items. First, I topologically sort the group graph to establish group ordering. 
    Then I topologically sort the items within each group and concatenate the results. This guarantees that group contiguity and dependency constraints are both respected." */

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Assign a unique group to every item that has group = -1.
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }
        // Build the item graph and group graph.
        Map<Integer, Set<Integer>> itemGraph = new HashMap<>();
        Map<Integer, Set<Integer>> groupGraph = new HashMap<>();
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];
        for (int i = 0; i < n; i++) {
            itemGraph.put(i, new HashSet<>());
        }
        for (int i = 0; i < m; i++) {
            groupGraph.put(i, new HashSet<>());
        }
        // Build dependency graphs.
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                // Item dependency: prev -> i.
                if (itemGraph.get(prev).add(i)) {
                    itemIndegree[i]++;
                }
                // Group dependency: group[prev] -> group[i].
                if (group[prev] != group[i]) {
                    int prevGroup = group[prev];
                    int currGroup = group[i];
                    if (groupGraph.get(prevGroup).add(currGroup)) {
                        groupIndegree[currGroup]++;
                    }
                }
            }
        }
        // Topologically sort the groups.
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);
        if (groupOrder.size() != m) {
            return new int[0];
        }
        // Collect items belonging to each group.
        Map<Integer, List<Integer>> groupItems = new HashMap<>();
        for (int i = 0; i < n; i++) {
            groupItems.computeIfAbsent(group[i], k -> new ArrayList<>()).add(i);
        }
        List<Integer> result = new ArrayList<>();
        // Topologically sort items separately inside each group.
        for (int g : groupOrder) {
            List<Integer> items = groupItems.get(g);
            Map<Integer, Set<Integer>> localGraph = new HashMap<>();
            int[] localIndegree = new int[n];
            for (int item : items) {
                localGraph.put(item, new HashSet<>());
            }
            // Include only dependencies where both items belong to this group.
            for (int item : items) {
                for (int prev : beforeItems.get(item)) {
                    if (group[prev] == g) {
                        if (localGraph.get(prev).add(item)) {
                            localIndegree[item]++;
                        }
                    }
                }
            }
            List<Integer> localOrder = topoSort(localGraph, localIndegree);
            if (localOrder.size() != items.size()) {
                return new int[0];
            }
            result.addAll(localOrder);
        }
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
    private List<Integer> topoSort(Map<Integer, Set<Integer>> adj,int[] indegree) {
        Queue<Integer> que = new LinkedList<>();
        for (int node : adj.keySet()) {
            if (indegree[node] == 0) {
                que.add(node);
            }
        }
        List<Integer> result = new ArrayList<>();
        while (!que.isEmpty()) {
            int curr = que.poll();
            result.add(curr);
            for (int next : adj.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    que.add(next);
                }
            }
        }
        return result.size() == adj.size()? result: new ArrayList<>();
    }
}

// Time Complexity :- O(N + M + E).
// Space Complexity :- O(N + M + E).
