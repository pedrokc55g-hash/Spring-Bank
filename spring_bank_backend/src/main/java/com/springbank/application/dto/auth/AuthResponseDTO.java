package com.springbank.application.dto.auth;

import java.time.LocalDateTime;
import java.util.UUID;

public record AuthResponseDTO (
    UUID id,
    String username,
    String email,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    String accessToken
) {}

