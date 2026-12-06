# Ancestor Nodes in DAG

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a Directed Acyclic Graph (DAG) with  **V**  vertices numbered from  **0**  to  **V - 1**, represented as an adjacency list  **adj[][]**, where adj[u] contains all vertices directly reachable from vertex u.

Return a 2D array containing all ancestors of each vertex, sorted in ascending order.

A vertex u is considered an ancestor of vertex v if there exists a directed path from u to v in the graph.

 **Examples:** 

```
Input: adj[][] = [[4], [2], [], [], [1, 3]]

Output: [[], [0, 4], [0, 1, 4], [0, 4], [0]]
Explanation: 
There is no ancestor of 0.
Ancestors of 1 are 0, 4.
Ancestors of 2 are 0, 1, 4.
Ancestors of 3 are 0, 4.
Ancestors of 4 is 0.

```

```
Input: adj[][] = [[1, 2], [2], [3], []]

Output: [[], [0], [0, 1], [0, 1, 2]]
Explanation:
There is no ancestor of 0.
Ancestors of 1 is 0.
Ancestors of 2 are 0, 1.
Ancestors of 3 are 0, 1, 2.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T11:25:15.309Z  

```java


class Solution {

    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        // Create an empty ancestor list for each vertex
        for (int i = 0; i < V; i++) {
            ans.add(new ArrayList<>());
        }

        // Run DFS from every vertex
        for (int i = 0; i < V; i++) {

            boolean[] visited = new boolean[V];

            dfs(i, i, adj, visited, ans);
        }

        // Sort ancestors in ascending order
        for (int i = 0; i < V; i++) {
            Collections.sort(ans.get(i));
        }

        return ans;
    }

    private void dfs(int source, int node,
                     ArrayList<ArrayList<Integer>> adj,
                     boolean[] visited,
                     ArrayList<ArrayList<Integer>> ans) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {

            if (!visited[neighbor]) {

                visited[neighbor] = true;

                // Add source as an ancestor
                ans.get(neighbor).add(source);

                dfs(source, neighbor, adj, visited, ans);
            }
        }
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/ancestor-nodes-in-dag/1)