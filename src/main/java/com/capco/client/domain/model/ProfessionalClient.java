package com.capco.client.domain.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public final class ProfessionalClient extends Client {
    @NotBlank(message = "companyName should not be blank") String companyName;
    String vatNumber;
    @NotBlank(message = "businessRegistrationNumber should not be blank") String businessRegistrationNumber;
    @NotNull(message = "annualRevenue should not be null") Integer annualRevenue;

    public String companyName() {
        return companyName;
    }

    public ProfessionalClient setCompanyName(String companyName) {
        this.companyName = companyName;
        return this;
    }

    public String vatNumber() {
        return vatNumber;
    }

    public ProfessionalClient setVatNumber(String vatNumber) {
        this.vatNumber = vatNumber;
        return this;
    }

    public String businessRegistrationNumber() {
        return businessRegistrationNumber;
    }

    public ProfessionalClient setBusinessRegistrationNumber(String businessRegistrationNumber) {
        this.businessRegistrationNumber = businessRegistrationNumber;
        return this;
    }

    public Integer annualRevenue() {
        return annualRevenue;
    }

    public ProfessionalClient setAnnualRevenue(Integer annualRevenue) {
        this.annualRevenue = annualRevenue;
        return this;
    }
}
