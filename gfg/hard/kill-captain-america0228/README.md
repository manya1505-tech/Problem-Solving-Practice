# Reachable Rooms

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a directed graph with  **n**  rooms and unidirectional gates represented by a 2D array  **gates[][]**, where each gate connects one room to another, find the number of rooms that are reachable from all other rooms.

A room is considered  **reachable**  from another room if there exists a direct gate or a path consisting of one or more gates connecting them.

Return the total number of rooms that can be reached from every other room.

 **Examples:** 

```
Input: n = 5, gates[][] = [[1, 2], [2, 3], [3, 4], [4, 3], [5, 4]]
Output: 2
Explanation: Vertices 3 and 4 are reachable from all rooms.
 
Rooms 3 and 4 form a cycle, so each of them is reachable from the other. Also, rooms 1, 2, and 5 can reach this group of rooms. 
```

```
Input: n = 2, gates[][] = [[1, 2]]
Output: 1
Explanation: There is a directed gate from room 1 to room 2. Therefore, room 2 is reachable from every other room, whereas room 1 is not reachable from room 2. Hence, the answer is 1.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T11:47:35.681Z  

```java

import java.util.*;

class Solution {

    public int reachableRooms(int n, int[][] gates) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
            rev.add(new ArrayList<>());
        }

        // Build original and reversed graphs
        for (int[] edge : gates) {

            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            rev.get(v).add(u);
        }

        boolean[] visited = new boolean[n + 1];
        ArrayList<Integer> order = new ArrayList<>();

        // First pass: iterative DFS
        for (int i = 1; i <= n; i++) {

            if (visited[i]) {
                continue;
            }

            Stack<Integer> nodes = new Stack<>();
            Stack<Integer> indexes = new Stack<>();

            nodes.push(i);
            indexes.push(0);
            visited[i] = true;

            while (!nodes.isEmpty()) {

                int node = nodes.peek();
                int idx = indexes.pop();

                if (idx < adj.get(node).size()) {

                    indexes.push(idx + 1);

                    int neighbor = adj.get(node).get(idx);

                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        nodes.push(neighbor);
                        indexes.push(0);
                    }

                } else {

                    nodes.pop();
                    order.add(node);
                }
            }
        }

        // Second pass: find SCCs in reversed graph
        Arrays.fill(visited, false);

        int[] component = new int[n + 1];
        int[] componentSize = new int[n + 1];

        Arrays.fill(component, -1);

        int sccCount = 0;

        for (int i = order.size() - 1; i >= 0; i--) {

            int start = order.get(i);

            if (visited[start]) {
                continue;
            }

            Stack<Integer> st = new Stack<>();
            st.push(start);
            visited[start] = true;

            while (!st.isEmpty()) {

                int node = st.pop();

                component[node] = sccCount;
                componentSize[sccCount]++;

                for (int neighbor : rev.get(node)) {

                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        st.push(neighbor);
                    }
                }
            }

            sccCount++;
        }

        // Identify SCCs with outgoing edges
        boolean[] hasOutgoing = new boolean[sccCount];

        for (int[] edge : gates) {

            int u = edge[0];
            int v = edge[1];

            if (component[u] != component[v]) {
                hasOutgoing[component[u]] = true;
            }
        }

        // Count sink SCCs
        int sinkCount = 0;
        int answer = 0;

        for (int i = 0; i < sccCount; i++) {

            if (!hasOutgoing[i]) {
                sinkCount++;
                answer = componentSize[i];
            }
        }

        return sinkCount == 1 ? answer : 0;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/kill-captain-america0228/1)