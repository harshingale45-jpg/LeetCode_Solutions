
class Solution {

    public boolean validPath(int n, int[][] edges, int source, int destination) {

        // Step 1: Create adjacency list
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // Step 2: Add edges
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        // Step 3: Create visited array
        boolean[] visited = new boolean[n];

        // Step 4: Start DFS
        return dfs(source, destination, graph, visited);
    }

    public boolean dfs(int current, int destination,
                       ArrayList<ArrayList<Integer>> graph,
                       boolean[] visited) {

        // Destination found
        if (current == destination) {
            return true;
        }

        visited[current] = true;

        // Visit neighbours
        for (int neighbour : graph.get(current)) {

            if (!visited[neighbour]) {

                if (dfs(neighbour, destination, graph, visited)) {
                    return true;
                }
            }
        }

        return false;
    }
}

    