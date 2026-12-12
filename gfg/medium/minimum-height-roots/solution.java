
import java.util.*;

class Solution {

    public ArrayList<Integer> minHeightRoot(
        ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        ArrayList<Integer> result = new ArrayList<>();

        if (V == 1) {
            result.add(0);
            return result;
        }

        int[] degree = new int[V];

        Queue<Integer> q = new LinkedList<>();

        // Calculate degree and find leaf nodes
        for (int i = 0; i < V; i++) {

            degree[i] = adj.get(i).size();

            if (degree[i] == 1) {
                q.offer(i);
            }
        }

        int remaining = V;

        // Remove leaves layer by layer
        while (remaining > 2) {

            int size = q.size();

            remaining -= size;

            for (int i = 0; i < size; i++) {

                int leaf = q.poll();

                for (int neighbor : adj.get(leaf)) {

                    degree[neighbor]--;

                    if (degree[neighbor] == 1) {
                        q.offer(neighbor);
                    }
                }

                degree[leaf] = 0;
            }
        }

        // Remaining nodes are the minimum height roots
        while (!q.isEmpty()) {
            result.add(q.poll());
        }

        return result;
    }
}
