package com.springbank.presentation.controller;

import com.springbank.application.dto.auth.AuthResponseDTO;
import com.springbank.application.dto.auth.SignInRequestDTO;
import com.springbank.application.dto.auth.SignUpRequestDTO;
import com.springbank.application.usecase.auth.SignInUseCase;
import com.springbank.application.usecase.auth.SignUpUseCase;
import com.springbank.application.usecase.auth.VerifyUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final SignUpUseCase signUpUseCase;
    private final SignInUseCase signInUseCase;
    private final VerifyUseCase verifyUseCase;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponseDTO> signup(@Valid @RequestBody SignUpRequestDTO signUpRequest) {
        var result = this.signUpUseCase.execute(signUpRequest);
        return ResponseEntity.ok().body(result);
    }

    @PostMapping("/signin")
    public ResponseEntity<AuthResponseDTO> signing(@Valid @RequestBody SignInRequestDTO signInRequestDTO) {
        var result = this.signInUseCase.execute(signInRequestDTO);
        return ResponseEntity.ok().body(result);
    }

    @GetMapping("/verify")
    public ResponseEntity<AuthResponseDTO> verify(@AuthenticationPrincipal String sub) {
        var result = this.verifyUseCase.execute(sub);
        return ResponseEntity.ok().body(result);
    }
}
