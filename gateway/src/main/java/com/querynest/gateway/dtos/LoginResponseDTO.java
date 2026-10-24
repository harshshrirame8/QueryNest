package com.querynest.gateway.dtos;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDTO {
    private String accessToken;
    private Instant createdAt;
    private Instant expiresAt;
}
