# M-Coloring Problem

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected graph consisting of  **V**  vertices numbered from 0 to V - 1, represented by an adjacency list  **adj[][]**, and an integer  **m**, check whether the graph can be colored using at most  **m different colors**  such that no two adjacent vertices have the same color.

 **Note:**  The graph may be connected or disconnected.

 **Examples:** 

```
Input: adj[][] = [[1, 3, 2], [0, 3], [3, 0], [1, 2, 0]], m = 3
Output: true
Explanation: It is possible to color the given graph using 3 colors, for example, one of the possible ways vertices can be colored as follows:

Vertex 0: Color 1
Vertex 1: Color 2
Vertex 2: Color 2
Vertex 3: Color 3

```

```
Input: adj[][] = [[1, 2], [0, 2], [0, 1]], m = 2
Output: false
Explanation: It is not possible to color the given graph using only 2 colors because vertices 0, 1, and 2 form a triangle.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T09:47:47.553Z  

```java

class Solution {

    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int V = adj.size();

        int[] color = new int[V];

        return solve(0, adj, m, color, V);
    }

    boolean solve(int node, ArrayList<ArrayList<Integer>> adj,
                  int m, int[] color, int V) {

        // All vertices have been successfully colored
        if (node == V) {
            return true;
        }

        // Try every available color
        for (int c = 1; c <= m; c++) {

            if (isSafe(node, c, adj, color)) {

                // Assign color
                color[node] = c;

                // Recursively color the next vertex
                if (solve(node + 1, adj, m, color, V)) {
                    return true;
                }

                // Backtracking: remove the assigned color
                color[node] = 0;
            }
        }

        return false;
    }

    boolean isSafe(int node, int c,
                   ArrayList<ArrayList<Integer>> adj,
                   int[] color) {

        // Check all adjacent vertices
        for (int neighbour : adj.get(node)) {

            if (color[neighbour] == c) {
                return false;
            }
        }

        return true;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/m-coloring-problem-1587115620/1)