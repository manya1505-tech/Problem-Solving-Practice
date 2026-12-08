
import java.util.*;

class Solution {

    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int V = adj.size();

        // Min Heap: {weight, vertex}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        boolean[] visited = new boolean[V];

        // Start from vertex 0
        pq.offer(new int[]{0, 0});

        int mstWeight = 0;

        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int weight = current[0];
            int node = current[1];

            // Skip already visited vertices
            if (visited[node]) {
                continue;
            }

            // Include vertex in MST
            visited[node] = true;
            mstWeight += weight;

            // Explore adjacent vertices
            for (ArrayList<Integer> edge : adj.get(node)) {

                int neighbor = edge.get(0);
                int edgeWeight = edge.get(1);

                if (!visited[neighbor]) {
                    pq.offer(new int[]{edgeWeight, neighbor});
                }
            }
        }

        return mstWeight;
    }
}
