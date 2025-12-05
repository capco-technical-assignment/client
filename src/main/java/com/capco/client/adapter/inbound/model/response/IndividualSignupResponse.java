package com.capco.client.adapter.inbound.model.response;

public record IndividualSignupResponse(
        String clientType,
        String firstName,
        String lastName,
        String email) implements SignupResponse {
}
