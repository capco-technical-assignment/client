package com.capco.client.adapter.inbound.model.request;

import jakarta.validation.constraints.NotBlank;

public record IndividualClientRequest(
        @NotBlank(message = "clientType should not be blank") String clientType,
        @NotBlank(message = "firstName should not be blank") String firstName,
        @NotBlank(message = "lastName should not be blank") String lastName,
        @NotBlank(message = "email should not be blank") String email,
        @NotBlank(message = "password should not be blank") String password,
        @NotBlank(message = "addressLine1 should not be blank") String addressLine1,
        String addressLine2,
        String street,
        String city,
        String state,
        String postalCode,
        @NotBlank(message = "country should not be blank") String country
) implements ClientRequest {
}
