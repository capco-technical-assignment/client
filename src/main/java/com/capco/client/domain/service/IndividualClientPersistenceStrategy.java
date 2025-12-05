package com.capco.client.domain.service;

import com.capco.client.domain.constants.ClientType;
import com.capco.client.domain.ddd.DomainService;
import com.capco.client.domain.exception.ClientRegistrationException;
import com.capco.client.domain.exception.InvalidClientIdException;
import com.capco.client.domain.model.Client;
import com.capco.client.domain.model.IndividualClient;
import com.capco.client.domain.port.inbound.ClientPersistenceStrategy;
import com.capco.client.domain.port.outbound.ClientPersistence;
import com.capco.client.domain.port.outbound.Encrypter;

import java.util.Optional;

@DomainService
public class IndividualClientPersistenceStrategy implements ClientPersistenceStrategy {

    private final Encrypter encrypter;
    private final ClientPersistence clientPersistence;

    public IndividualClientPersistenceStrategy(ClientPersistence clientPersistence, Encrypter encrypter) {
        this.clientPersistence = clientPersistence;
        this.encrypter = encrypter;
    }

    @Override
    public boolean support(ClientType clientType) {
        return clientType == ClientType.INDIVIDUAL;
    }

    @Override
    public Client registerClients(Client request) {
        IndividualClient individualClient = (IndividualClient) request;
        return Optional.ofNullable(individualClient)
                .filter(this::isValidateClient)
                .map(client -> client.setPassword(encrypter.encrypt(client.password())))
                .map(clientPersistence::saveClient)
                .orElseThrow(() -> new ClientRegistrationException("Error registering individual client"));

    }

    @Override
    public Client updateClientInformation(Long id, Client request) {

        IndividualClient existingClientRecord = (IndividualClient) clientPersistence.getClientById(id)
                .orElseThrow(() -> new InvalidClientIdException("Client update failed! Client with id: " + id + " is not found"));

        return clientPersistence.saveClient(updateClientRecord(existingClientRecord, (IndividualClient) request));
    }

    private boolean isValidateClient(IndividualClient individualClient) {
        return Optional.ofNullable(individualClient)
                .filter(client -> client.firstName() != null && !client.firstName().isBlank())
                .filter(client -> client.lastName() != null && !client.lastName().isBlank())
                .isPresent();
    }

    private Client updateClientRecord(IndividualClient existingClientRecord, IndividualClient request) {
        return existingClientRecord
                .setFirstName(request.firstName() != null ? request.firstName() : existingClientRecord.firstName())
                .setLastName(request.lastName() != null ? request.lastName() : existingClientRecord.lastName())
                .setClientType(request.clientType() != null ? request.clientType() : existingClientRecord.clientType())
                .setAddress(request.address() != null ? request.address() : existingClientRecord.address());
    }
}
