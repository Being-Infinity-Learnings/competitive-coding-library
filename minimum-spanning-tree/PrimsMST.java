class PrimsMST {
        // TIME COMPLEXITY: O(E log V), where E is the number of edges and V is the number of vertices
    // SPACE COMPLEXITY: O(V + E)
    int primsAlgorithmPriorityQueue(int v, List<List<int[]>> graph) {
        boolean[] visited = new boolean[v];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.add(new int[]{0, 0}); // Start with vertex 0 and weight 0
        int totalWeight = 0;

        while (!pq.isEmpty()) {
            int[] current = pq.remove();
            int vertex = current[0];
            int weight = current[1];

            if (visited[vertex]) {
                continue;
            }

            visited[vertex] = true;
            totalWeight += weight;

            for (int i = 0; i < graph.get(vertex).size(); i++) {
                int[] edge = graph.get(vertex).get(i);
                int neighbor = edge[0];
                int edgeWeight = edge[1];
                if (!visited[neighbor] && edgeWeight < dist[neighbor]) {
                    dist[neighbor] = edgeWeight;
                    pq.add(new int[]{neighbor, edgeWeight});
                }
            }
        }

        return totalWeight;
    }

    // Time Complexity: O(E log V), where E is the number of edges and V is the number of vertices in the graph.
    // Space Complexity: O(V), where V is the number of vertices in the graph.
    int primsAlgorithmPriorityQueueEdgeRelaxation(int v, List<List<int[]>> graph) {
        int[] dist = new int[v];
        Arrays.fill(dist, Integer.MAX_VALUE);

        boolean[] visited = new boolean[v];

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        dist[0] = 0; // Start with vertex 0
        pq.add(new int[]{0, 0}); // {vertex, weight}

        while (!pq.isEmpty()) {
            int[] current = pq.remove();
            int vertex = current[0];
            int weight = current[1];

            if (visited[vertex]) {
                continue;
            }

            visited[vertex] = true;
            totalWeight += weight;

            for (int i = 0; i < graph.get(vertex).size(); i++) {
                int[] edge = graph.get(vertex).get(i);
                int neighbor = edge[0];
                int edgeWeight = edge[1]; 
                if (!visited[neighbor] && edgeWeight < dist[neighbor]) {
                    dist[neighbor] = edgeWeight;
                    pq.add(new int[]{neighbor, edgeWeight});
                }
            }
            
        }
        int totalWeight = 0;
        for (int i = 0; i < v; i++) {
            if (dist[i] != Integer.MAX_VALUE) {
                totalWeight += dist[i];
            }
        }
        return totalWeight;
    }


    // Time Complexity: O(E log V), where E is the number of edges and V is the number of vertices.
    // Space Complexity: O(V), where V is the number of vertices.
    int primsAlgorithmTreeSet(int v, List<List<int[]> graph) {
        boolean[] visited = new boolean[v];
        TreeSet<int[]> treeSet = new TreeSet<>((a, b) -> a[1] - b[1]);
        treeSet.add(new int[]{0, 0}); // Start with vertex 0 and weight 0
        int totalWeight = 0;

        while (!treeSet.isEmpty()) {
            int[] current = treeSet.pollFirst();
            int vertex = current[0];
            int weight = current[1];

            if (visited[vertex]) {
                continue;
            }

            visited[vertex] = true;
            totalWeight += weight;

            for (int i = 0; i < graph.get(vertex).size(); i++) {
                int[] edge = graph.get(vertex).get(i);
                int neighbor = edge[0];
                int edgeWeight = edge[1];
                if (!visited[neighbor] && edgeWeight < dist[neighbor]) {
                    dist[neighbor] = edgeWeight;
                    treeSet.add(new int[]{neighbor, edgeWeight});
                }
            }
        }

        return totalWeight;
    }
}
