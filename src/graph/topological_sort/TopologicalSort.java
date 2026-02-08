package graph.topological_sort;

import graph.Queue;

import java.util.Arrays;

public class TopologicalSort {
    int vertex;
    int[] indegree;
    int[][] matrix;

    TopologicalSort(int vertex) {
        this.vertex = vertex;
        indegree = new int[vertex];
        matrix = new int[vertex][vertex];
    }

    static void main() {
        TopologicalSort tSort = new TopologicalSort(5);

        tSort.addEdge(0, 1);
        tSort.addEdge(0, 2);
        tSort.addEdge(1, 3);
        tSort.addEdge(2, 1);
        tSort.addEdge(2, 3);
        tSort.addEdge(2, 4);
        tSort.addEdge(3, 4);

        tSort.printGraph();

        tSort.solveTopologicalSort();
    }

    void addEdge(int source, int destination) {
        matrix[source][destination] = 1;
    }

    void solveTopologicalSort() {
        Arrays.fill(indegree, 0);

        for (int i = 0; i < vertex; i++) {
            for (int j = 0; j < vertex; j++) {
                if (matrix[i][j] != 0) {
                    indegree[j]++;
                }
            }
        }

        Queue queue = new Queue(vertex);

        for (int i = 0; i < vertex; i++) {
            if (indegree[i] == 0) {
                queue.enqueue(indegree[i]);
            }
        }

        while (!queue.isEmpty()) {
            int x = queue.dequeue();
            System.out.print(x + " -> ");

            for (int j = 0; j < vertex; j++) {
                if (matrix[x][j] != 0) {
                    indegree[j]--;
                    if (indegree[j] == 0) {
                        queue.enqueue(j);
                    }
                }
            }
        }
    }

    public void printGraph() {
        for (int i = 0; i < matrix.length; i++) {
            System.out.print(i + " -> ");
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] != 0) {
                    System.out.print(j + " ");
                }
            }
            System.out.println();
        }
    }
}
