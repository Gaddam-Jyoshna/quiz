package com.quiz.multiplayer.util;

import java.util.*;

public class LeaderboardHeap {

    private PriorityQueue<Map.Entry<Long, Integer>> minHeap =
            new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));

    private final int K = 10;

    public void add(Map.Entry<Long, Integer> entry) {

        minHeap.add(entry);

        if (minHeap.size() > K) {
            minHeap.poll();
        }
    }

    public List<Map.Entry<Long, Integer>> getTopK() {

        List<Map.Entry<Long, Integer>> list = new ArrayList<>(minHeap);

        list.sort((a, b) -> b.getValue() - a.getValue());

        return list;
    }
}