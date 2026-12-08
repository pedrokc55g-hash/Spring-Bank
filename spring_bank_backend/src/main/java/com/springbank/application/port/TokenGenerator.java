package com.springbank.application.port;

import com.springbank.domain.entity.User;

public interface TokenGenerator {
    String generateToken(User user);
    String validateToken(String token);
}
