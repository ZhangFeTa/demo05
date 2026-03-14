package com.example.app.auth.domain.repository;

import com.example.app.auth.domain.entity.User;
import java.util.Optional;

/**
 * Domain Repository Interface
 * This isolates the Service layer from MyBatis-Plus details.
 */
public interface UserRepository {
    Optional<User> findByUsername(String username);
    User save(User user);
    Optional<User> findById(Long id);
}
