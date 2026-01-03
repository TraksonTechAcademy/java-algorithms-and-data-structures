package com.ragouguelaba.algo.arrays;

import java.util.*;

public final class TopK {
    private TopK() {}

    public static List<Integer> topKLargest(int[] nums, int k) {
        if (k <= 0) return List.of();
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : nums) {
            pq.add(x);
            if (pq.size() > k) pq.poll();
        }
        List<Integer> out = new ArrayList<>(pq);
        out.sort(Collections.reverseOrder());
        return out;
    }
}
