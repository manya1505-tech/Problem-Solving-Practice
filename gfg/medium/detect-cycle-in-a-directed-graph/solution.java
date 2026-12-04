
class Solution {

    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();
        int[] visited = new int[V];

        // Check all connected components
        for (int i = 0; i < V; i++) {

            if (visited[i] == 0) {
                if (dfs(i, adj, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    boolean dfs(int node, ArrayList<ArrayList<Integer>> adj,
                int[] visited) {

        // 1 means currently in recursion stack
        visited[node] = 1;

        for (int neighbour : adj.get(node)) {

            // Cycle found
            if (visited[neighbour] == 1) {
                return true;
            }

            // Visit unvisited neighbour
            if (visited[neighbour] == 0) {

                if (dfs(neighbour, adj, visited)) {
                    return true;
                }
            }
        }

        // 2 means completely processed
        visited[node] = 2;

        return false;
    }
}
