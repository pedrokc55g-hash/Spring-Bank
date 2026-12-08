package com.springbank.domain.repository;

import com.springbank.domain.entity.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    User save(User user);

    Optional<User> findByEmail(String email);
    Optional<User> findById(UUID id);
}
