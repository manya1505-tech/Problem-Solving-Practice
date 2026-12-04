# Directed Graph Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a directed graph with  **V**  vertices, numbered from 0 to V - 1, represented by an adjacency list  **adj[][]**, where adj[u] contains all vertices reachable from vertex u through a directed edge, check whether the graph contains a cycle.

Return true if cycle exists, otherwise; return false.

 **Note:** The graph may have multiple connected components. Self-loops are allowed, but repeated edges are not allowed.

 **Examples:** 

```
Input: adj[][] = [[1], [2], [0, 3], []]

Output: true
Explanation: The diagram clearly shows a cycle 0 -> 1 -> 2 -> 0.
```

```
Input: adj[][] = [[1, 2], [2], [3], []]

Output: false
Explanation: The graph does not contain any cycle.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T12:02:50.798Z  

```java

class Solution {

    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();
        int[] visited = new int[V];

        // Check all connected components
        for (int i = 0; i < V; i++) {

            if (visited[i] == 0) {
                if (dfs(i, adj, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    boolean dfs(int node, ArrayList<ArrayList<Integer>> adj,
                int[] visited) {

        // 1 means currently in recursion stack
        visited[node] = 1;

        for (int neighbour : adj.get(node)) {

            // Cycle found
            if (visited[neighbour] == 1) {
                return true;
            }

            // Visit unvisited neighbour
            if (visited[neighbour] == 0) {

                if (dfs(neighbour, adj, visited)) {
                    return true;
                }
            }
        }

        // 2 means completely processed
        visited[node] = 2;

        return false;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1)