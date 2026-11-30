# Count Paths Between Two Vertices

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a Directed Acyclic Graph (DAG) with  **V** vertices numbered from  **0**  to **V - 1**, represented by an adjacency list  **adj[][]**, where adj[i] contains all vertices reachable from vertex i through a directed edge.

You are also given two vertices  **u**  and  **v**, count the total number of distinct paths from vertex u to vertex v. If no path exists between vertex u and vertex v, return 0.

 **Note:**  Since the number of distinct paths can be very large, return modulo 109 + 7.

 **Examples:** 

```
Input: adj[][] = [[1, 2, 4], [3, 4], [4], [2], []], u = 0, v = 4
Output: 4
Explanation: 

There are 4 paths from 0 to 4.
0 -> 4
0 -> 1 -> 4
0 -> 2 -> 4
0 -> 1 -> 3 -> 2 -> 4.

```

```
Input: adj[][] = [[1, 3], [2, 3], [3], []], u = 0, v = 3
Output: 3
Explanation:

There are 3 paths from 0 to 3.
0 -> 3
0 -> 1 -> 3
0 -> 1 -> 2 -> 3.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T13:39:53.265Z  

```java

class Solution {
    static final int MOD = 1000000007;

    public int countPaths(ArrayList<ArrayList<Integer>> adj,
                          int src, int dest) {

        int V = adj.size();

        // Step 1: Calculate indegree
        int[] indegree = new int[V];

        for (int i = 0; i < V; i++) {
            for (int neighbor : adj.get(i)) {
                indegree[neighbor]++;
            }
        }

        // Step 2: Topological Sort using BFS
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < V; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        ArrayList<Integer> topo = new ArrayList<>();

        while (!queue.isEmpty()) {
            int node = queue.poll();
            topo.add(node);

            for (int neighbor : adj.get(node)) {
                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        // Step 3: DP array
        int[] dp = new int[V];

        dp[src] = 1;

        // Step 4: Count paths
        for (int node : topo) {

            for (int neighbor : adj.get(node)) {

                dp[neighbor] = (int)(
                    (dp[neighbor] + (long) dp[node]) % MOD
                );
            }
        }

        // Step 5: Return answer
        return dp[dest];
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1)