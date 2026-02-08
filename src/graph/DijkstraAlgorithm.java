package graph;

import java.util.Arrays;

public class DijkstraAlgorithm {
    int vertex;
    int[][] matrix;

    DijkstraAlgorithm(int vertex) {
        this.vertex = vertex;
        matrix = new int[vertex][vertex];
    }

    static void main() {
        DijkstraAlgorithm da = new DijkstraAlgorithm(5);

        da.addEdge(0, 1, 5);
        da.addEdge(0, 2, 6);
        da.addEdge(1, 2, 3);
        da.addEdge(1, 3, 10);
        da.addEdge(2, 3, 8);
        da.addEdge(3, 4, 5);

        da.performDijkstra(0, 4);

    }

    void addEdge(int source, int destination, int weight) {
        matrix[source][destination] = matrix[destination][source] = weight;
    }

    void performDijkstra(int source, int destination) {
        int[] distance = new int[vertex];
        boolean[] visited = new boolean[vertex];
        int[] path = new int[vertex];

        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(path, -1);
        distance[source] = 0;

        for (int i = 0; i < vertex; i++) {
            int min = Integer.MAX_VALUE;
            int u = -1;

            // Pick nearest unvisited edge
            for (int j = 0; j < vertex; j++) {
                if (!visited[j] && distance[j] < min) {
                    min = distance[j];
                    u = j;
                }
            }
            visited[u] = true;

            // Relax neighbors
            for (int v = 0; v < vertex; v++) {
                if (!visited[v] && matrix[u][v] != 0 && distance[u] + matrix[u][v] < distance[v]) {
                    distance[v] = Math.min(distance[v], distance[u] + matrix[u][v]); // destination, source + weight
                    path[v] = u;
                }
            }
        }
        printPath(path, destination);
    }

    void printPath(int[] path, int v) {
        if (v == -1) return;
        printPath(path, path[v]);
        System.out.print(v + " -> ");
    }

}
