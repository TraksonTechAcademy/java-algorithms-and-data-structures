package com.ragouguelaba.algo;

import com.ragouguelaba.algo.arrays.TopK;
import com.ragouguelaba.algo.ds.UnionFind;
import com.ragouguelaba.algo.graph.*;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AlgoTests {

    @Test
    void bfsAndDfs_workOnSmallGraph() {
        Graph g = new Graph(5);
        g.addUndirectedEdge(0, 1);
        g.addUndirectedEdge(1, 2);
        g.addUndirectedEdge(0, 3);
        g.addUndirectedEdge(3, 4);

        List<Integer> bfs = Traversal.bfs(g, 0);
        assertEquals(List.of(0, 1, 3, 2, 4), bfs);

        List<Integer> dfs = Traversal.dfs(g, 0);
        assertEquals(5, dfs.size());
        assertEquals(0, dfs.get(0));
    }

    @Test
    void dijkstra_shortestPaths() {
        var g = Dijkstra.newWeightedDigraph(4);
        Dijkstra.addEdge(g, 0, 1, 1);
        Dijkstra.addEdge(g, 0, 2, 5);
        Dijkstra.addEdge(g, 1, 2, 1);
        Dijkstra.addEdge(g, 2, 3, 1);
        Dijkstra.addEdge(g, 1, 3, 6);

        int[] dist = Dijkstra.shortestPaths(g, 0);
        assertArrayEquals(new int[]{0, 1, 2, 3}, dist);
    }

    @Test
    void unionFind_basic() {
        UnionFind uf = new UnionFind(5);
        assertFalse(uf.connected(0, 1));
        uf.union(0, 1);
        uf.union(1, 2);
        assertTrue(uf.connected(0, 2));
        assertEquals(3, uf.componentSize(0));
    }

    @Test
    void topK_largest() {
        int[] nums = {3, 1, 9, 7, 2, 8};
        assertEquals(List.of(9, 8, 7), TopK.topKLargest(nums, 3));
    }
}
