package com.springbank.application.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignInRequestDTO(
    @NotBlank @Email String email,
    @NotBlank @Size(min = 6) String password
) { }
