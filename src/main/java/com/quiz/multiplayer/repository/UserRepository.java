package com.quiz.multiplayer.repository;

import com.quiz.multiplayer.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}