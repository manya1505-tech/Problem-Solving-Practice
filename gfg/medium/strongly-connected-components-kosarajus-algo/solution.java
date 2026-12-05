
class Solution {

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();

        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        // Step 1: Perform DFS and store vertices by finishing time
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs1(i, adj, visited, stack);
            }
        }

        // Step 2: Reverse the graph
        ArrayList<ArrayList<Integer>> transpose = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            transpose.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {
            for (int neighbor : adj.get(i)) {
                transpose.get(neighbor).add(i);
            }
        }

        // Step 3: DFS on transposed graph
        boolean[] visited2 = new boolean[V];
        int count = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();

            if (!visited2[node]) {
                count++;
                dfs2(node, transpose, visited2);
            }
        }

        return count;
    }

    // First DFS: Store nodes according to finishing time
    private void dfs1(int node, ArrayList<ArrayList<Integer>> adj,
                      boolean[] visited, Stack<Integer> stack) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs1(neighbor, adj, visited, stack);
            }
        }

        stack.push(node);
    }

    // Second DFS: Count strongly connected components
    private void dfs2(int node, ArrayList<ArrayList<Integer>> adj,
                      boolean[] visited) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs2(neighbor, adj, visited);
            }
        }
    }
}
