package com.capco.client.adapter.inbound.model.request;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = "username should not be blank") String username,
        @NotBlank(message = "password should not be blank") String password) {
}
