package graph;

public class AdjacencyList {
    int vertex;
    LinkedList[] list;

    AdjacencyList(int vertex) {
        this.vertex = vertex;
        list = new LinkedList[vertex];

        for (int i = 0; i < vertex; i++) {
            list[i] = new LinkedList();
        }
    }

    static void main() {
        AdjacencyList list = new AdjacencyList(5);
        list.addEdge(0, 1);
        list.addEdge(0, 3);
        list.addEdge(1, 2);
        list.addEdge(1, 3);
        list.addEdge(2, 4);
        list.addEdge(3, 4);

        list.printGraph();
    }

    void addEdge(int source, int destination) {
        if (source >= 0 && source <= vertex && destination >= 0 && destination <= vertex) {
            list[source].addNode(destination);
            list[destination].addNode(source);
        }
    }

    void printGraph() {
        for (int i = 0; i < vertex; i++) {
            System.out.print(i + " -> ");
            LinkedList.Node current = list[i].head;
            while (current != null) {
                System.out.print(current.data + " ");
                current = current.next;
            }
            System.out.println();
        }
    }
}
