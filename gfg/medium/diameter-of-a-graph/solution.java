
import java.util.*;

class Solution {

    public int diameter(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        // First BFS from vertex 0
        int[] first = bfs(0, V, adj);

        // Find the farthest vertex
        int farthest = 0;

        for (int i = 0; i < V; i++) {
            if (first[i] > first[farthest]) {
                farthest = i;
            }
        }

        // Second BFS from the farthest vertex
        int[] second = bfs(farthest, V, adj);

        // Find maximum distance
        int diameter = 0;

        for (int d : second) {
            diameter = Math.max(diameter, d);
        }

        return diameter;
    }

    private int[] bfs(int src, int V,
                      ArrayList<ArrayList<Integer>> adj) {

        int[] dist = new int[V];
        Arrays.fill(dist, -1);

        Queue<Integer> q = new LinkedList<>();

        dist[src] = 0;
        q.offer(src);

        while (!q.isEmpty()) {

            int node = q.poll();

            for (int neighbor : adj.get(node)) {

                if (dist[neighbor] == -1) {

                    dist[neighbor] = dist[node] + 1;
                    q.offer(neighbor);
                }
            }
        }

        return dist;
    }
}
