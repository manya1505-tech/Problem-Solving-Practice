# Longest Cycle in Special Graph

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a directed special graph where each vertex has at most one outgoing edge, find the length of the longest cycle in the graph.  The graph is given as adjacency list  **adj[][]**.

Return -1 if the graph contains no cycle.

 **Examples:** 

```
Input: adj[][] = [[5], [0], [4], [1], [6], [6], [3]]

Output: 5
Explanation: The longest cycle in the graph is: 0 -> 5 -> 6 -> 3 -> 1 -> 0.The cycle contains 5 distinct vertices, so its length is 5.
```

```
Input: adj[][] = [[1], [2], [3], [0], [1], [4], [2], [6]]

Output: 4
Explanation: The longest cycle in the graph is: 0 -> 1 -> 2 -> 3 -> 0. Therefore, the longest cycle has length 4.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T07:22:54.826Z  

```java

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

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/length-of-longest-cycle-in-a-graph/1)