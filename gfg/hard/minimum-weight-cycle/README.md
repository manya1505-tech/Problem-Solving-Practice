# Minimum Weight Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an undirected and weighted graph represented by an adjacency list  **adj[][][]**, where adj[u] contains pairs [v, w] representing an edge between vertices  **u**  and  **v**  with weight  **w**.

Find the minimum weight cycle in the graph and return its total weight.

 **Note:** The graph is guaranteed to contain at least one cycle.

 **Examples:** 

```
Input: adj[][][] = [[[1, 2], [4, 3]], [[0, 2], [2, 2], [3, 1], [4, 1]], [[1, 2], [3, 4]], [[1, 1], [2, 4]], [[1, 1], [0, 3]]]

Output: 6
Explanation: 

Minimum-weighted cycle is  0 -> 1 -> 4 -> 0 with a total weight of 6(2 + 1 + 3).
```

```
Input: adj[][][] = [[[1, 3], [4, 1]], [[0, 3], [2, 2], [4, 2], [3, 1]], [[1, 2], [3, 3]], [[1, 1], [4, 2], [2, 3]], [[0, 1], [1, 2], [3, 2]]]

Output: 5
Explanation: 

Minimum-weighted cycle is  1 -> 3 -> 4 -> 1 with a total weight of 5(1 + 2 + 2).

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T09:25:47.370Z  

```java

import java.util.*;

class Solution {

    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int V = adj.size();
        int ans = Integer.MAX_VALUE;

        // Try removing every undirected edge
        for (int u = 0; u < V; u++) {

            for (ArrayList<Integer> edge : adj.get(u)) {

                int v = edge.get(0);
                int w = edge.get(1);

                // Process each undirected edge only once
                if (u < v) {

                    // Find the corresponding reverse edge
                    ArrayList<Integer> reverse = null;

                    for (ArrayList<Integer> e : adj.get(v)) {
                        if (e.get(0) == u && e.get(1) == w) {
                            reverse = e;
                            break;
                        }
                    }

                    // Find shortest path without this edge
                    int dist = dijkstra(
                        u, v, V, adj, edge, reverse
                    );

                    if (dist != Integer.MAX_VALUE) {
                        ans = Math.min(ans, dist + w);
                    }
                }
            }
        }

        return ans;
    }

    private int dijkstra(
        int src, int dest, int V,
        ArrayList<ArrayList<ArrayList<Integer>>> adj,
        ArrayList<Integer> blocked1,
        ArrayList<Integer> blocked2) {

        int[] dist = new int[V];

        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        dist[src] = 0;
        pq.offer(new int[]{0, src});

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int d = curr[0];
            int node = curr[1];

            if (d != dist[node]) {
                continue;
            }

            if (node == dest) {
                return d;
            }

            for (ArrayList<Integer> edge : adj.get(node)) {

                // Skip only the selected undirected edge
                if (edge == blocked1 || edge == blocked2) {
                    continue;
                }

                int neighbor = edge.get(0);
                int weight = edge.get(1);

                if (dist[node] + weight < dist[neighbor]) {

                    dist[neighbor] = dist[node] + weight;

                    pq.offer(new int[]{dist[neighbor], neighbor});
                }
            }
        }

        return Integer.MAX_VALUE;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-weight-cycle/1)