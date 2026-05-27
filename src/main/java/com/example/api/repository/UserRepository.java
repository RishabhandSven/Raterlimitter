package com.example.api.repository;

import com.example.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    
    // Spring Boot literally reads this method name and writes the SQL for you:
    // SELECT * FROM users WHERE email = ?
    Optional<User> findByEmail(String email);
}