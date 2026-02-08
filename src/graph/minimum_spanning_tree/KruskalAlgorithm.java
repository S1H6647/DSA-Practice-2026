package graph.minimum_spanning_tree;

public class KruskalAlgorithm {
    static void main() {
        int vertex = 8;
        System.out.println(findMST(vertex));
    }

    static int findMST(int vertex) {
        int result = 1;
        int pow = vertex - 2;
        for (int i = 1; i <= pow; i++) {
            result *= vertex;
        }
        return result;
    }
    
}
