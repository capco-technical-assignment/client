package com.capco.client.adapter.outbound.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;
import lombok.experimental.Accessors;

@Getter
@Setter
@Builder
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain=true)
public class ProfessionalDetails {

    @Column(name = "companyName", length = 100)
    String companyName;

    @Column(name = "vatNumber", length = 100)
    String vatNumber;

    @Column(name = "businessRegistrationNumber", length = 100)
    String businessRegistrationNumber;

    @Column(name = "annualRevenue")
    Integer annualRevenue;
}
