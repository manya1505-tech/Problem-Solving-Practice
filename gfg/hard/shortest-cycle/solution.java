
import java.util.*;

class Solution {

    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();
        int ans = Integer.MAX_VALUE;

        // Run BFS from every vertex
        for (int src = 0; src < V; src++) {

            int[] dist = new int[V];
            int[] parent = new int[V];

            Arrays.fill(dist, -1);
            Arrays.fill(parent, -1);

            Queue<Integer> q = new LinkedList<>();

            dist[src] = 0;
            q.offer(src);

            while (!q.isEmpty()) {

                int node = q.poll();

                for (int neighbor : adj.get(node)) {

                    // If neighbor is not visited
                    if (dist[neighbor] == -1) {

                        dist[neighbor] = dist[node] + 1;
                        parent[neighbor] = node;

                        q.offer(neighbor);
                    }

                    // If already visited and not the parent
                    else if (parent[node] != neighbor) {

                        int cycleLength =
                            dist[node] + dist[neighbor] + 1;

                        ans = Math.min(ans, cycleLength);
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
