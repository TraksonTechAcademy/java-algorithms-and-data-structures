package com.ragouguelaba.algo.graph;

import java.util.*;

public final class Traversal {
    private Traversal() {}

    public static List<Integer> bfs(Graph g, int start) {
        boolean[] seen = new boolean[g.size()];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();

        seen[start] = true;
        q.add(start);
        while (!q.isEmpty()) {
            int u = q.removeFirst();
            order.add(u);
            for (int v : g.neighbors(u)) {
                if (!seen[v]) {
                    seen[v] = true;
                    q.addLast(v);
                }
            }
        }
        return order;
    }

    public static List<Integer> dfs(Graph g, int start) {
        boolean[] seen = new boolean[g.size()];
        ArrayDeque<Integer> st = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();

        st.push(start);
        while (!st.isEmpty()) {
            int u = st.pop();
            if (seen[u]) continue;
            seen[u] = true;
            order.add(u);

            List<Integer> nbrs = new ArrayList<>(g.neighbors(u));
            Collections.reverse(nbrs);
            for (int v : nbrs) {
                if (!seen[v]) st.push(v);
            }
        }
        return order;
    }
}
