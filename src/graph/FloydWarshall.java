package graph;

public class FloydWarshall {
    int[][] d; // Distance matrix
    int vertex;

    FloydWarshall(int vertex) {
        this.vertex = vertex;
        d = new int[vertex][vertex];

        for (int i = 0; i < d.length; i++) {
            for (int j = 0; j < d.length; j++) {
                if (i == j) d[i][j] = 0; // Diagonal is 0
                d[i][j] = 9999;
            }
        }
    }

    static void main() {
        FloydWarshall f = new FloydWarshall(4);

        f.addEdge(0, 1, 3);
        f.addEdge(0, 3, 5);
        f.addEdge(1, 0, 2);
        f.addEdge(2, 1, 1);
        f.addEdge(3, 2, 2);
        f.addEdge(3, 1, 8);

        f.solve(f.d);

        f.printMatrix();
    }

    void addEdge(int source, int destination, int weight) {
        d[source][destination] = weight; // Directed graph
    }

    void solve(int[][] d) {
        // Intermediate element vertex
        for (int k = 0; k < d.length; k++) {
            // Source vertex
            for (int i = 0; i < d.length; i++) {
                // Destination vertex
                for (int j = 0; j < d.length; j++) {
                    d[i][j] = Math.min(d[i][j], d[i][k] + d[k][j]);
                }
            }
        }

//        System.out.println(Arrays.deepToString(d));
    }

    void printMatrix() {
        for (int[] row : d) {
            for (int val : row) {
                if (val == 9999) System.out.print("INF ");
                else System.out.print(val + "  ");
            }
            System.out.println();
        }
    }
}
