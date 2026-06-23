package com.quiz.multiplayer.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class LeaderboardService {

    // HashMap = fast lookup (DSA use)
    private final Map<Long, Integer> scoreMap = new HashMap<>();

    // Update score
    public void updateScore(Long userId, int marks) {
        scoreMap.put(userId,
                scoreMap.getOrDefault(userId, 0) + marks);
    }

    // Top K using Heap
    public List<Map.Entry<Long, Integer>> getTopK(int k) {

        PriorityQueue<Map.Entry<Long, Integer>> maxHeap =
                new PriorityQueue<>(
                        (a, b) -> b.getValue() - a.getValue()
                );

        maxHeap.addAll(scoreMap.entrySet());

        List<Map.Entry<Long, Integer>> result = new ArrayList<>();

        while (k-- > 0 && !maxHeap.isEmpty()) {
            result.add(maxHeap.poll());
        }

        return result;
    }

    public Map<Long, Integer> getAllScores() {
        return scoreMap;
    }
}