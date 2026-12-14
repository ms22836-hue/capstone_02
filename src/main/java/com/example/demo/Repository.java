package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface Repository extends JpaRepository<User, Integer> {
    // 이 한 줄을 추가해 주세요!
    Optional<User> findByUsername(String username);
    List<User> findByStatus(String status);
}

