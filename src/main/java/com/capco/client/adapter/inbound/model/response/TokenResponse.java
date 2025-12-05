package com.capco.client.adapter.inbound.model.response;

public record TokenResponse(String accessToken, long expiresAt) {
}
