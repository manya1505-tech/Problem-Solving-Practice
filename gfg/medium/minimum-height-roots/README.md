# Minimum Height Roots

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected graph with tree characteristics, consisting of  **V**  vertices numbered from  **0**  to **V-1**, represented by an adjacency list  **adj[][]**, where adj[u] contains all vertices connected to vertex u.

Any vertex can be chosen as the root of the tree. Find all the vertices that, when chosen as the root, result in the minimum possible height of the tree.

 **Note:**  The height of a rooted tree is defined as the maximum number of edges on the path from the root to any leaf node. Return the resulting vertices in any order.

 **Examples:** 

```
Input: adj[][] = [[2], [2], [0, 1, 3], [2, 4], [3]]
   
Output: [2, 3]
Explanation: If we choose vertices 2 or 3 as the root, the resulting tree has the minimum possible height, which is 2.
  

```

```
Input: adj[][] = [[1, 2, 3], [0], [0], [0]]
   
Output: [0]
Explanation: Only vertex 0 as root gives the minimum possible height, which is 1.
  
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T05:53:32.307Z  

```java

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

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-height-roots/1)