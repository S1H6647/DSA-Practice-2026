package heuristic_algorithm;

import java.util.Arrays;

public class AStar {
    static int[] heuristicTable = {5, 6, 4, 0};
    int[][] matrix;
    int vertex;

    AStar(int vertex) {
        this.vertex = vertex;
        matrix = new int[vertex][vertex];
    }

    static void main() {
        AStar a = new AStar(4);

        a.addEdge(0, 1, 1);
        a.addEdge(0, 2, 4);
        a.addEdge(1, 3, 3);
        a.addEdge(2, 3, 2);

//        a.print();

        a.findShortestPath(0, 3);
    }

    void addEdge(int source, int destination, int weight) {
        matrix[source][destination] = weight;
    }

    void findShortestPath(int start, int goal) {
        boolean[] visited = new boolean[vertex];
        int[] distance = new int[vertex];
        int[] parent = new int[vertex];

        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        distance[start] = 0;

        while (true) {
            int u = -1;
            int minF = Integer.MAX_VALUE;

            for (int i = 0; i < vertex; i++) {
                if (!visited[i] && distance[i] + heuristicTable[i] < minF) {
                    minF = distance[i] + heuristicTable[i];
                    u = i;
                }
            }

            if (u == -1) return;

            if (u == goal) {
                printPath(parent, start, goal);
                return;
            }

            visited[u] = true;

            for (int v = 0; v < vertex; v++) {
                if (matrix[u][v] != 0 && !visited[v]) {
                    int newG = distance[u] + matrix[u][v];
                    if (newG < distance[v]) {
                        distance[v] = newG;
                        parent[v] = u;
                    }
                }
            }
        }
    }

    void print() {
        for (int i = 0; i < vertex; i++) {
            System.out.print(i + " -> ");
            for (int j = 0; j < vertex; j++) {
                if (matrix[i][j] != 0) {
                    System.out.print(j + " ");
                }
            }
            System.out.println();
        }
    }

    void printPath(int[] parent, int start, int goal) {
        int[] path = new int[vertex];
        int index = 0;

        int current = goal;
        while (current != -1) {
            path[index++] = current;
            current = parent[current];
        }

        for (int i = index - 1; i >= 0; i--) {
            System.out.print(path[i]);
            if (i > 0) System.out.print(" -> ");
        }
        System.out.println();
    }


}
