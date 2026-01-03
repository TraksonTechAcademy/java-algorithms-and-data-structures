package com.ragouguelaba.algo.graph;

import java.util.*;

public final class Dijkstra {
    private Dijkstra() {}

    public static class Edge {
        public final int to;
        public final int w;
        public Edge(int to, int w) { this.to = to; this.w = w; }
    }

    public static List<List<Edge>> newWeightedDigraph(int n) {
        List<List<Edge>> g = new ArrayList<>(n);
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        return g;
    }

    public static void addEdge(List<List<Edge>> g, int u, int v, int w) {
        g.get(u).add(new Edge(v, w));
    }

    public static int[] shortestPaths(List<List<Edge>> g, int src) {
        int n = g.size();
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.add(new int[]{0, src});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int d = cur[0], u = cur[1];
            if (d != dist[u]) continue;
            for (Edge e : g.get(u)) {
                if (dist[u] != Integer.MAX_VALUE && dist[u] + e.w < dist[e.to]) {
                    dist[e.to] = dist[u] + e.w;
                    pq.add(new int[]{dist[e.to], e.to});
                }
            }
        }
        return dist;
    }
}
