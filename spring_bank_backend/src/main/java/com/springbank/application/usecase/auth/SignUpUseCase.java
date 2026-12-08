package com.springbank.application.usecase.auth;

import com.springbank.application.dto.auth.AuthResponseDTO;
import com.springbank.application.dto.auth.SignUpRequestDTO;
import com.springbank.application.exception.UserAlreadyExistsException;
import com.springbank.application.port.PasswordHasher;
import com.springbank.application.port.TokenGenerator;
import com.springbank.domain.entity.User;
import com.springbank.domain.repository.UserRepository;
import com.springbank.domain.vo.Money;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SignUpUseCase {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final TokenGenerator tokenGenerator;

    public AuthResponseDTO execute(SignUpRequestDTO signUpRequest) {
        var userWithExistingEmail = this.userRepository.findByEmail(signUpRequest.email());

        if(userWithExistingEmail.isPresent()) {
            throw new UserAlreadyExistsException();
        }

        var signupUser = new User();
        signupUser.setUsername(signUpRequest.username());
        signupUser.setEmail(signUpRequest.email());
        signupUser.setBalance(Money.ZERO);

        var passwordHash = this.passwordHasher.hash(signUpRequest.password());
        signupUser.setPasswordHash(passwordHash);

        var user = this.userRepository.save(signupUser);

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
