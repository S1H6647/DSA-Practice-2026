package graph.minimum_spanning_tree;

import java.util.Arrays;

public class Prims {
    int vertex;
    int[][] matrix;

    Prims(int vertex) {
        this.vertex = vertex;
        matrix = new int[vertex][vertex];
    }

    static void main() {
        Prims prims = new Prims(7);
        prims.addEdge(0, 1, 28);
        prims.addEdge(0, 5, 10);
        prims.addEdge(1, 2, 16);
        prims.addEdge(1, 6, 14);
        prims.addEdge(2, 3, 12);
        prims.addEdge(3, 4, 22);
        prims.addEdge(3, 6, 18);
        prims.addEdge(4, 5, 25);
        prims.addEdge(4, 6, 24);

        prims.printGraph();

        prims.usePrimsAlgorithm(0);
    }

    void addEdge(int source, int destination, int weight) {
        matrix[source][destination] = weight;
        matrix[destination][source] = weight;
    }

    int findMinVertex(int[] distance, boolean[] visited) {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < vertex; i++) {
            if (!visited[i] && distance[i] < min) {
                min = distance[i];
                minIndex = i;
            }
        }
        return minIndex;
    }

    void usePrimsAlgorithm(int source) {
        boolean[] visited = new boolean[vertex]; // Track visited vertex
        int[] distance = new int[vertex]; // Store minimum weight connecting each vertex
        int[] parent = new int[vertex]; // Store the structure of MST

        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(visited, false);

        distance[source] = 0;
        parent[source] = -1;
        for (int count = 0; count < vertex; count++) {

            int u = findMinVertex(distance, visited);

            if (u == -1) return;

            visited[u] = true;

            // Relaxation of neighbors
            for (int v = 0; v < vertex; v++) {
                if (matrix[u][v] != 0 && !visited[v] && matrix[u][v] < distance[v]) {
                    distance[v] = matrix[u][v];
                    parent[v] = u;
                }
            }
        }

        printMST(parent, distance);
    }

    void printMST(int[] parent, int[] distance) {
        System.out.println("Edge \tWeight");
        int totalWeight = 0;
        for (int i = 0; i < vertex; i++) {
            if (parent[i] != -1) {
                System.out.println(parent[i] + " - " + i + " \t" + distance[i]);
                totalWeight += distance[i];
            }
        }
        System.out.println("Total MST Weight: " + totalWeight);
    }

    void printGraph() {
        for (int i = 0; i < vertex; i++) {
            System.out.print(i + " -> ");
            for (int j = 0; j < vertex; j++) {
                if (matrix[i][j] != 0)
                    System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
