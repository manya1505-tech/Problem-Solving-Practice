
class Solution {

    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int V = adj.size();

        int[] color = new int[V];

        return solve(0, adj, m, color, V);
    }

    boolean solve(int node, ArrayList<ArrayList<Integer>> adj,
                  int m, int[] color, int V) {

        // All vertices have been successfully colored
        if (node == V) {
            return true;
        }

        // Try every available color
        for (int c = 1; c <= m; c++) {

            if (isSafe(node, c, adj, color)) {

                // Assign color
                color[node] = c;

                // Recursively color the next vertex
                if (solve(node + 1, adj, m, color, V)) {
                    return true;
                }

                // Backtracking: remove the assigned color
                color[node] = 0;
            }
        }

        return false;
    }

    boolean isSafe(int node, int c,
                   ArrayList<ArrayList<Integer>> adj,
                   int[] color) {

        // Check all adjacent vertices
        for (int neighbour : adj.get(node)) {

            if (color[neighbour] == c) {
                return false;
            }
        }

        return true;
    }
}
