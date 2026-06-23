package com.quiz.multiplayer.service;

import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class QuizService {

    private Map<Long, Integer> userScores = new ConcurrentHashMap<>();

    // update score
    public void updateScore(Long userId, int marks) {
        userScores.merge(userId, marks, Integer::sum);
    }

    // reset score (useful for new quiz)
    public void resetScore(Long userId) {
        userScores.put(userId, 0);
    }

    // get all scores
    public Map<Long, Integer> getAllScores() {
        return Collections.unmodifiableMap(userScores);
    }
}