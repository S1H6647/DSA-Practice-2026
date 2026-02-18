package graph.minimum_spanning_tree;

import java.util.*;

public class Kruskal {

    public static void main(String[] args) {
        // Map vertices A..F to indices 0..5
        Map<Character, Integer> id = new HashMap<>();
        char[] V = {'A', 'B', 'C', 'D', 'E', 'F'};
        for (int i = 0; i < V.length; i++) id.put(V[i], i);

        List<Edge> edges = Arrays.asList(
                new Edge('A', 'C', 1),
                new Edge('D', 'E', 2),
                new Edge('B', 'D', 3),
                new Edge('A', 'B', 4),
                new Edge('C', 'D', 4),
                new Edge('B', 'C', 5),
                new Edge('C', 'E', 6),
                new Edge('E', 'F', 7),
                new Edge('D', 'F', 8),
                new Edge('B', 'E', 9)
        );

        // Sort edges by weight
        edges.sort(Comparator.comparingInt(e -> e.w));

        DSU dsu = new DSU(V.length);
        List<Edge> mst = new ArrayList<>();
        int total = 0;

        for (Edge e : edges) {
            int u = id.get(e.u);
            int v = id.get(e.v);

            if (dsu.union(u, v)) {
                mst.add(e);
                total += e.w;
                if (mst.size() == V.length - 1) break;
            }
        }

        System.out.println("MST edges:");
        for (Edge e : mst) {
            System.out.println(e.u + " - " + e.v + " : " + e.w);
        }
        System.out.println("Total weight = " + total);
    }

    static class Edge {
        char u, v;
        int w;

        Edge(char u, char v, int w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }
    }

    static class DSU {
        int[] parent, rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]); // path compression
            return parent[x];
        }

        boolean union(int a, int b) {
            int pa = find(a), pb = find(b);
            if (pa == pb) return false; // would create cycle

            if (rank[pa] < rank[pb]) parent[pa] = pb;
            else if (rank[pb] < rank[pa]) parent[pb] = pa;
            else {
                parent[pb] = pa;
                rank[pa]++;
            }
            return true;
        }
    }
}
