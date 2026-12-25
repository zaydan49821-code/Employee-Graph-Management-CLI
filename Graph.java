package finalDs;

public class Graph {
    int vertices;
    int[][] adjMatrix;

    public Graph(int v) {
        vertices = v;
        adjMatrix = new int[v][v];

        for (int i = 0; i < v; i++)
            for (int j = 0; j < v; j++)
                adjMatrix[i][j] = Integer.MAX_VALUE;
    }

    public void addEdge(int src, int dest, int weight) {
        adjMatrix[src][dest] = weight;
    }
}

