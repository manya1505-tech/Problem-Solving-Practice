

class Solution {

    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        // Create an empty ancestor list for each vertex
        for (int i = 0; i < V; i++) {
            ans.add(new ArrayList<>());
        }

        // Run DFS from every vertex
        for (int i = 0; i < V; i++) {

            boolean[] visited = new boolean[V];

            dfs(i, i, adj, visited, ans);
        }

        // Sort ancestors in ascending order
        for (int i = 0; i < V; i++) {
            Collections.sort(ans.get(i));
        }

        return ans;
    }

    private void dfs(int source, int node,
                     ArrayList<ArrayList<Integer>> adj,
                     boolean[] visited,
                     ArrayList<ArrayList<Integer>> ans) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {

            if (!visited[neighbor]) {

                visited[neighbor] = true;

                // Add source as an ancestor
                ans.get(neighbor).add(source);

                dfs(source, neighbor, adj, visited, ans);
            }
        }
    }
}
