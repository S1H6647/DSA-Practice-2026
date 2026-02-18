package graph.minimum_spanning_tree;

public class DetectCycleUndirected {
    int[] parent;

    DetectCycleUndirected(int n) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    static void main() {
        DetectCycleUndirected d = new DetectCycleUndirected(5);

        System.out.println(d.union(0, 1));
        System.out.println(d.union(1, 2));
        System.out.println(d.union(2, 3));
        System.out.println(d.union(3, 4));
        System.out.println(d.union(4, 1));
//        System.out.println(d.find(0));
//        System.out.println(d.find(1));
    }

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    boolean union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py)
            return true; // cycle detected

        parent[px] = py;
        return false;
    }
}
