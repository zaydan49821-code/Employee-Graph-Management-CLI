package finalDs;

import java.util.Arrays;

public class BellmanFord {
    public static void Bellman(Graph g, int start, int target) {
        int v = g.vertices;
        int[] distance = new int[v];
        int[] parent = new int[v];
        boolean apdat=false;

        // Fill with big number
        Arrays.fill(distance, 9999);
        Arrays.fill(parent, -1);
        distance[start] = 0;

        // Big loop to find shortest road
        for (int i = 1; i < v; i++) {
        	apdat=false;
            for (int u = 0; u < v; u++) {
                for (int nextNode = 0; nextNode < v; nextNode++) {
                    if (g.adjMatrix[u][nextNode] != Integer.MAX_VALUE) {
                        if (distance[u] + g.adjMatrix[u][nextNode] < distance[nextNode]) {
                            distance[nextNode] = distance[u] + g.adjMatrix[u][nextNode];
                            parent[nextNode] = u;
                            apdat=true;
                        }
                    }
                }
            }
            if(apdat==false) break;
        }
       

        System.out.print("The Road is: ");
        printWay(parent, target);
        System.out.println("\nDistance cost = " + distance[target]);
    }

    private static void printWay(int[] parent, int now) {
        if (now == -1) return;
        printWay(parent, parent[now]);
        System.out.print((now + 1) + " ");
    }
}