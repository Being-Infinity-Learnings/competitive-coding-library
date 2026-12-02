class Edge {
    int src, dest, weight;
    Edge(int s, int d, int w) {
        src = s;
        dest = d;
        weight = w;
    }
}
class KruskalMST {
    // TIME:  ElogE + E = O(ElogE)
    // SPACE:  E (edges) + V (DSU) = E + V = O(E + V)
    int kruskalsMST(List<Edge> edges, int numVertices) {
        // Sort edges by weight
        edges.sort((a, b) => a.weight - b.weight);

        // Create a disjoint set to keep track of connected components
        DisjointSet ds(numVertices);

        int mstWeight = 0;
        int edgesInMST = 0;

        for (const Edge& edge : edges) {
            if (ds.areConnected(edge.src, edge.dest) == false) {
                ds.join(edge.src, edge.dest);
                mstWeight += edge.weight;
                edgesInMST++;
            }
            if (edgesInMST == numVertices - 1) {
                break;
            }
        }
        return mstWeight;
    }
}
