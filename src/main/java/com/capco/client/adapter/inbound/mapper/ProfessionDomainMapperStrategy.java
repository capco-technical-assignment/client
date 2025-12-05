package com.capco.client.adapter.inbound.mapper;

import com.capco.client.adapter.inbound.model.request.ClientRequest;
import com.capco.client.adapter.inbound.model.request.ProfessionalClientRequest;
import com.capco.client.adapter.inbound.model.response.ProfessionalSignupResponse;
import com.capco.client.adapter.inbound.model.response.SignupResponse;
import com.capco.client.domain.constants.ClientType;
import com.capco.client.domain.model.Address;
import com.capco.client.domain.model.Client;
import com.capco.client.domain.model.ProfessionalClient;
import org.springframework.stereotype.Component;

@Component
public class ProfessionDomainMapperStrategy implements ClientTypeMapperStrategy {

    @Override
    public boolean supports(String clientType) {
        return clientType.equals(ClientType.PROFESSIONAL.name());
    }

    @Override
    public Client toClient(ClientRequest clientRequest) {
        ProfessionalClientRequest professionalClientRequest = (ProfessionalClientRequest) clientRequest;
        Address address = new Address(null, professionalClientRequest.addressLine1(), professionalClientRequest.addressLine2(),
                professionalClientRequest.street(), professionalClientRequest.city(), professionalClientRequest.state(),
                professionalClientRequest.postalCode(), professionalClientRequest.country());

        return new ProfessionalClient()
                .setCompanyName(professionalClientRequest.companyName())
                .setVatNumber(professionalClientRequest.vatNumber())
                .setBusinessRegistrationNumber(professionalClientRequest.businessRegistrationNumber())
                .setAnnualRevenue(professionalClientRequest.annualRevenue())
                .setClientType(ClientType.valueOf(professionalClientRequest.clientType()))
                .setEmail(professionalClientRequest.email())
                .setPassword(professionalClientRequest.password())
                .setAddress(address);
    }

    @Override
    public ClientRequest toClientRequest(Client client) {
        ProfessionalClient professionalClient = (ProfessionalClient) client;
        Address address = professionalClient.address();
        return new ProfessionalClientRequest(
                professionalClient.clientType().name(),
                professionalClient.email(),
                professionalClient.password(),
                address.addressLine1(),
                address.addressLine2(),
                address.street(),
                address.city(),
                address.state(),
                address.postalCode(),
                address.country(),
                professionalClient.companyName(),
                professionalClient.vatNumber(),
                professionalClient.businessRegistrationNumber(),
                professionalClient.annualRevenue()
        );
    }

    @Override
    public SignupResponse toSignupResponse(Client client) {
        ProfessionalClient professionalClient = (ProfessionalClient) client;
        return new ProfessionalSignupResponse(
                professionalClient.clientType().name(),
                professionalClient.companyName(),
                professionalClient.email());
    }
}
