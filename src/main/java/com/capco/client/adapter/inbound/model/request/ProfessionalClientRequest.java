package com.capco.client.adapter.inbound.model.request;

import jakarta.validation.constraints.NotBlank;

public record ProfessionalClientRequest (
        @NotBlank(message = "clientType should not be blank") String clientType,
        @NotBlank(message = "email should not be blank") String email,
        @NotBlank(message = "password should not be blank") String password,
        @NotBlank(message = "addressLine1 should not be blank") String addressLine1,
        String addressLine2,
        String street,
        String city,
        String state,
        String postalCode,
        @NotBlank(message = "country should not be blank") String country,
        @NotBlank(message = "companyName should not be blank") String companyName,
        String vatNumber,
        @NotBlank(message = "businessRegistrationNumber should not be blank") String businessRegistrationNumber,
        @NotBlank(message = "annualRevenue should not be blank") Integer annualRevenue
) implements ClientRequest {
}
