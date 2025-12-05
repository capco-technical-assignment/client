package com.capco.client.adapter.inbound.mapper;

import com.capco.client.adapter.inbound.model.request.ClientRequest;
import com.capco.client.adapter.inbound.model.request.IndividualClientRequest;
import com.capco.client.adapter.inbound.model.response.IndividualSignupResponse;
import com.capco.client.adapter.inbound.model.response.SignupResponse;
import com.capco.client.domain.constants.ClientType;
import com.capco.client.domain.model.Address;
import com.capco.client.domain.model.Client;
import com.capco.client.domain.model.IndividualClient;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class IndividualDomainMapperStrategy implements ClientTypeMapperStrategy {

    @Override
    public boolean supports(String clientType) {
        return Objects.equals(clientType, ClientType.INDIVIDUAL.name());
    }

    @Override
    public Client toClient(ClientRequest clientRequest) {
        IndividualClientRequest individualClientRequest = (IndividualClientRequest) clientRequest;
        Address address = new Address(null, individualClientRequest.addressLine1(), individualClientRequest.addressLine2(),
                individualClientRequest.street(), individualClientRequest.city(), individualClientRequest.state(),
                individualClientRequest.postalCode(), individualClientRequest.country());

        return new IndividualClient()
                .setFirstName(individualClientRequest.firstName())
                .setLastName(individualClientRequest.lastName())
                .setClientType(ClientType.valueOf(individualClientRequest.clientType()))
                .setEmail(individualClientRequest.email())
                .setPassword(individualClientRequest.password())
                .setAddress(address);
    }

    @Override
    public ClientRequest toClientRequest(Client client) {
        IndividualClient individualClient = (IndividualClient) client;
        Address address = individualClient.address();
        return new IndividualClientRequest(
                individualClient.clientType().name(),
                individualClient.firstName(),
                individualClient.lastName(),
                individualClient.email(),
                individualClient.password(),
                address.addressLine1(),
                address.addressLine2(),
                address.street(),
                address.city(),
                address.state(),
                address.postalCode(),
                address.country()
        );
    }

    @Override
    public SignupResponse toSignupResponse(Client client) {
        IndividualClient individualClient = (IndividualClient) client;
        return new IndividualSignupResponse(
                individualClient.clientType().name(),
                individualClient.firstName(),
                individualClient.lastName(),
                individualClient.email());
    }
}
