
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
