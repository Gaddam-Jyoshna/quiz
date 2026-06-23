package com.quiz.multiplayer.controller;

import org.springframework.data.domain.Sort;
import com.quiz.multiplayer.entity.Question;
import com.quiz.multiplayer.entity.User;
import com.quiz.multiplayer.repository.QuestionRepository;
import com.quiz.multiplayer.repository.UserRepository;
import com.quiz.multiplayer.service.LeaderboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/quiz")
@CrossOrigin(origins = "*")
public class QuizController {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private LeaderboardService leaderboardService;

    // ---------------- QUESTIONS ----------------
    @GetMapping("/questions")
    public List<Question> getQuestions() {
        return questionRepository.findAll();
    }

    // ---------------- SUBMIT SCORE (DB + HEAP) ----------------
    @PostMapping("/submit")
    public String submit(@RequestParam Long userId,
                         @RequestParam int marks) {

        // 1. Update DB (MySQL)
        User user = userRepository.findById(userId).orElse(null);

        if (user != null) {
            user.setScore(user.getScore() + marks);
            userRepository.save(user);
        }

        // 2. Update Heap (DSA)
        leaderboardService.updateScore(userId, marks);

        return "Score Updated";
    }

    // ---------------- LEADERBOARD (TOP 10 - HEAP) ----------------
    @GetMapping("/leaderboard")
public List<User> leaderboard() {
    return userRepository.findAll(
        Sort.by(Sort.Direction.DESC, "score")
    );
}

    // ---------------- TOP 3 PLAYERS ----------------
    @GetMapping("/top")
    public List<Map.Entry<Long, Integer>> topPlayers() {
        return leaderboardService.getTopK(3);
    }
}