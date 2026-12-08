package com.springbank.application.usecase.auth;

import com.springbank.application.dto.auth.AuthResponseDTO;
import com.springbank.application.dto.auth.SignInRequestDTO;
import com.springbank.application.exception.InvalidCredentialsException;
import com.springbank.application.port.PasswordHasher;
import com.springbank.application.port.TokenGenerator;
import com.springbank.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SignInUseCase {
    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final TokenGenerator tokenGenerator;

    public AuthResponseDTO execute(SignInRequestDTO signUpRequest) {
        var user = userRepository
                       .findByEmail(signUpRequest.email())
                       .orElseThrow(InvalidCredentialsException::new);

        var passwordMatches = passwordHasher.matches(signUpRequest.password(), user.getPasswordHash());
        if(!passwordMatches) {
            throw new InvalidCredentialsException();
        }

        var token = tokenGenerator.generateToken(user);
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




