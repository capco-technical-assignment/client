package com.capco.client.domain.model;

public record Address(
        Long id,
        String addressLine1,
        String addressLine2,
        String street,
        String city,
        String state,
        String postalCode,
        String country
) {
}
