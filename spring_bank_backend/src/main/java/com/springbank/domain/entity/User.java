package com.springbank.domain.entity;

import com.springbank.domain.vo.Money;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private UUID id;
    private String username;
    private String email;
    private String passwordHash;
    private Money balance;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
