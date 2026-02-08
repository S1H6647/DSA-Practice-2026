package graph;

public class AdjacencyMatrix {
    int vertex;
    int[][] matrix; // source & destination

    public AdjacencyMatrix(int vertex) {
        this.vertex = vertex;
        matrix = new int[vertex][vertex];
    }

    static void main() {
        AdjacencyMatrix mat = new AdjacencyMatrix(5);
        mat.addEdge(0, 1);
        mat.addEdge(0, 3);
        mat.addEdge(1, 2);
        mat.addEdge(1, 3);
        mat.addEdge(2, 4);
        mat.addEdge(3, 4);

        mat.printGraph();

        System.out.print("BFT: ");
        mat.BreadthFirstSearch(0);
        System.out.println();
        System.out.print("DFS: ");
        mat.DepthFirstSearch(0, new boolean[mat.vertex]);
    }

    public void addEdge(int source, int destination) {
        if (source >= 0 && source < vertex && destination >= 0 && destination < vertex) {
            matrix[source][destination] = 1;
            matrix[destination][source] = 1;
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

    // Graph Traversal -> Breadth First Search & Depth First Search
    // Visited and Exploration
    void BreadthFirstSearch(int source) {
        Queue queue = new Queue(vertex);
        boolean[] visited = new boolean[vertex];

        queue.enqueue(source);
        visited[source] = true;

        while (!queue.isEmpty()) {
            int x = queue.dequeue();
            System.out.print(x + " ");
            for (int j = 0; j < vertex; j++) {
                if (matrix[x][j] != 0) {
                    if (!visited[j]) {
                        queue.enqueue(j);
                        visited[j] = true;
                    }
                }
            }
        }
    }

    void DepthFirstSearch(int source, boolean[] visited) {
        Stack stack = new Stack(vertex);
        stack.push(source);
        visited[source] = true;

        while (!stack.isEmpty()) {
            int x = stack.pop();
            System.out.print(x + " ");
            for (int j = 0; j < vertex; j++) {
                if (matrix[x][j] != 0) {
                    if (!visited[j]) {
                        DepthFirstSearch(j, visited);
                    }
                }
            }
        }

    }
}
