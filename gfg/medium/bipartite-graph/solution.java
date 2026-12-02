
class Solution {

    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        // -1 means the vertex is not colored
        int[] color = new int[V];
        Arrays.fill(color, -1);

        // Check all connected components
        for (int i = 0; i < V; i++) {

            if (color[i] == -1) {

                if (!bfs(i, adj, color)) {
                    return false;
                }
            }
        }

        return true;
    }

    private boolean bfs(int start,
                        ArrayList<ArrayList<Integer>> adj,
                        int[] color) {

        Queue<Integer> queue = new LinkedList<>();

        // Color starting vertex with 0
        color[start] = 0;
        queue.offer(start);

        while (!queue.isEmpty()) {

            int node = queue.poll();

            for (int neighbor : adj.get(node)) {

                // If neighbor is not colored
                if (color[neighbor] == -1) {

                    // Give opposite color
                    color[neighbor] = 1 - color[node];

                    queue.offer(neighbor);
                }

                // If adjacent vertices have same color
                else if (color[neighbor] == color[node]) {

                    return false;
                }
            }
        }

        return true;
    }
}
