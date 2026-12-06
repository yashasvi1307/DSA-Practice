
class Solution {
    List<Integer> path = new ArrayList<>();
    Map<Integer, List<Integer>> graph = new HashMap<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        // Build graph
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : outdegree.keySet()) {
            if (outdegree.get(node) - indegree.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        // DFS
        dfs(start);

        // Create answer
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(path.size() - 1 - i);
            ans[i][1] = path.get(path.size() - 2 - i);
        }

        return ans;
    }

    void dfs(int node) {
        List<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {
            int next = edges.remove(edges.size() - 1);
            dfs(next);
        }

        path.add(node);
    }
}
