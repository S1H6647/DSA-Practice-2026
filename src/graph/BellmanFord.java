package graph;

import java.util.Arrays;

public class BellmanFord {
    int vertex, edges;
    int[][] edge;
    int index = 0;

    BellmanFord(int vertex, int edges) {
        this.vertex = vertex;
        this.edges = edges;
        edge = new int[edges][3];
    }

    static void main() {
        BellmanFord ford = new BellmanFord(6, 9);

        ford.addEdge(0, 1, 6);
        ford.addEdge(0, 2, 4);
        ford.addEdge(0, 3, 5);
        ford.addEdge(1, 4, -1);
        ford.addEdge(2, 4, 3);
        ford.addEdge(3, 5, -1);
        ford.addEdge(4, 5, 3);
        ford.addEdge(3, 2, -1);
        ford.addEdge(2, 1, -2);

        ford.printEdge();

        int[] result = ford.runBellmanFordAlgorithm(ford.edge, 0);
        System.out.println(Arrays.toString(result));
    }

    void addEdge(int source, int destination, int weight) {
        edge[index][0] = source;
        edge[index][1] = destination;
        edge[index][2] = weight;
        index++;
    }

    void printEdge() {
        for (int i = 0; i < edges; i++) {
            System.out.println(
                    edge[i][0] + " -> " +
                            edge[i][1] + " (weight " +
                            edge[i][2] + ")"
            );
        }
    }


    int[] runBellmanFordAlgorithm(int[][] edge, int source) {
        int[] d = new int[vertex];

        Arrays.fill(d, Integer.MAX_VALUE);

        d[source] = 0;

        // v - 1 because first element is already 0
        for (int i = 0; i < vertex - 1; i++) {
            for (int j = 0; j < edges; j++) {
                int u = edge[j][0];
                int v = edge[j][1];
                int w = edge[j][2];

                if (d[u] + w < d[v]) {
                    d[v] = d[u] + w;
                }
            }
        }

        // Final relaxation
        for (int j = 0; j < edge.length; j++) {
            int u = edge[j][0];
            int v = edge[j][1];
            int w = edge[j][2];

            if (d[u] + w < d[v]) {
                return new int[]{1};
            }
        }

        return d;
    }
}
