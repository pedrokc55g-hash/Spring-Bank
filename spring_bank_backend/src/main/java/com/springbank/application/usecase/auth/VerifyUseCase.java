package com.springbank.application.usecase.auth;

import com.springbank.application.dto.auth.AuthResponseDTO;
import com.springbank.application.exception.UserNotFoundException;
import com.springbank.application.port.TokenGenerator;
import com.springbank.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VerifyUseCase {

    private final UserRepository userRepository;
    private final TokenGenerator tokenGenerator;

    public AuthResponseDTO execute(String sub) {
        var id = UUID.fromString(sub);
        var user = this.userRepository
                       .findById(id)
                       .orElseThrow(UserNotFoundException::new);

        var token = this.tokenGenerator.generateToken(user);
        return new AuthResponseDTO(
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getCreatedAt(),
            user.getUpdatedAt(),
            token
        );
    }
}
