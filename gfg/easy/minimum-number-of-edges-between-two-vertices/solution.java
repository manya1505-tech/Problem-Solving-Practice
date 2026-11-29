
import java.util.*;

class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int V = adj.size();

        int[] dist = new int[V];
        Arrays.fill(dist, -1);

        Queue<Integer> queue = new LinkedList<>();

        queue.add(u);
        dist[u] = 0;

        while (!queue.isEmpty()) {
            int node = queue.poll();

            if (node == v) {
                return dist[node];
            }

            for (int neighbour : adj.get(node)) {
                if (dist[neighbour] == -1) {
                    dist[neighbour] = dist[node] + 1;
                    queue.add(neighbour);
                }
            }
        }

        return -1;
    }
}
