package com.capco.client.domain.model;

public record Token(
        String accessToken,
        Long expiresAt
) {
}
