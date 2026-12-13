
import java.util.*;

class Solution {

    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        boolean[] visited = new boolean[V];

        // Stores the position of each vertex in the current path
        int[] pathIndex = new int[V];

        Arrays.fill(pathIndex, -1);

        int ans = -1;

        // Start traversal from every unvisited vertex
        for (int start = 0; start < V; start++) {

            if (visited[start]) {
                continue;
            }

            ArrayList<Integer> path = new ArrayList<>();

            int node = start;

            // Follow outgoing edges
            while (node != -1 && !visited[node]) {

                visited[node] = true;

                pathIndex[node] = path.size();

                path.add(node);

                // Each vertex has at most one outgoing edge
                if (adj.get(node).isEmpty()) {
                    node = -1;
                } else {
                    node = adj.get(node).get(0);
                }
            }

            // Check whether we found a cycle in the current path
            if (node != -1 && pathIndex[node] != -1) {

                int cycleLength = path.size() - pathIndex[node];

                ans = Math.max(ans, cycleLength);
            }

            // Reset path indexes for the current traversal
            for (int vertex : path) {
                pathIndex[vertex] = -1;
            }
        }

        return ans;
    }
}
