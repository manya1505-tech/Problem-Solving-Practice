# Graph Diameter

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected connected graph with V vertices numbered from  **0**  to  **V - 1**, represented as an adjacency list  **adj[][]**, where adj[u] contains all vertices directly connected to vertex u.

Find the diameter of the graph. Diameter of a graph is the number of edges in the longest path between any two vertices in the graph.

 **Note:**  The graph does not contain any cycles.

 **Examples:** 

```
Input: adj[][] = [[1, 4], [0, 3, 2], [1, 5], [1], [0], [2]]
    
Output: 4
Explanation: The longest path in the graph is from vertices 4 to vertices 5 (4 -> 0 -> 1 -> 2 -> 5).

```

```
Input: adj[][] = [[2, 4, 3], [3, 6], [0], [0, 1, 5], [0], [3], [1]]
    
Output: 4
Explanation: The longest path in the graph is from vertices 2 to vertices 6 (2 -> 0 -> 3 -> 1 -> 6).
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T05:51:47.504Z  

```java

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

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/diameter-of-a-graph/1)