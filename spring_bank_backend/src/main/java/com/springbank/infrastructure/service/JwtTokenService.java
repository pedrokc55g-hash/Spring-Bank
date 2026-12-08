package com.springbank.infrastructure.service;

import com.auth0.jwt.exceptions.JWTVerificationException;
import com.springbank.application.port.TokenGenerator;
import com.springbank.domain.entity.User;
import org.springframework.beans.factory.annotation.Value;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.JWT;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
public class JwtTokenService implements TokenGenerator {

    @Value("${security.jwt.token}")
    private String secretKey;

    @Override
    public String generateToken(User user) {
        Algorithm algorithm = Algorithm.HMAC256(secretKey);

        return JWT.create().withIssuer("spring-bank")
                   .withExpiresAt(Instant.now().plus(Duration.ofDays(2)))
                   .withSubject(user.getId().toString())
                   .sign(algorithm);
    }

    @Override
    public String validateToken(String token) {
        String formattedToken = token.replace("Bearer", "").trim();
        try {
            Algorithm algorithm = Algorithm.HMAC256(secretKey);

            return JWT.require(algorithm)
                       .build()
                       .verify(formattedToken)
                       .getSubject();
        } catch (JWTVerificationException ex) {
            ex.printStackTrace();
            return "";
        }
    }
}
