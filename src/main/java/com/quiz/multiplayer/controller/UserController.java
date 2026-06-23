package com.quiz.multiplayer.controller;

import com.quiz.multiplayer.entity.User;
import com.quiz.multiplayer.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // CREATE USER (Ravi / Anjali / John)
    @PostMapping("/create")
public User createUser(@RequestParam String username) {
    return userRepository.save(new User(username));
}
    // GET ALL USERS (for leaderboard)
    @GetMapping("/all")
    public java.util.List<User> getAllUsers() {
        return userRepository.findAll();
    }
}