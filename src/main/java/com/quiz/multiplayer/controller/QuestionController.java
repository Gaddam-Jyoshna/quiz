package com.quiz.multiplayer.controller;

import com.quiz.multiplayer.entity.Question;
import com.quiz.multiplayer.repository.QuestionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    private final QuestionRepository repo;

    public QuestionController(QuestionRepository repo) {
        this.repo = repo;
    }

    // ADD QUESTION
    @PostMapping
    public Question addQuestion(@RequestBody Question question) {
        return repo.save(question);
    }

    // GET ALL QUESTIONS
    @GetMapping
    public List<Question> getAllQuestions() {
        return repo.findAll();
    }
}