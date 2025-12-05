package com.capco.client.adapter.inbound.model.response;

public record ProfessionalSignupResponse(
        String clientType,
        String companyName,
        String email) implements SignupResponse {
}
