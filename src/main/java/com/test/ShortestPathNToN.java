package com.test;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class ShortestPathNToN {
    public static void main(String[] args) {
        PriorityQueue<Edge> pq = new PriorityQueue<>((e1, e2) -> Integer.compare(e1.cost, e2.cost));

        Map<int[], Integer> map = new HashMap<>();
        map.put(new int[] { 0, 0 }, 1);

        int i = 0;
    }

    private static void solve(int[][] graph) {

    }

    private static class Edge {
        int to;

        int cost;
    }
}
