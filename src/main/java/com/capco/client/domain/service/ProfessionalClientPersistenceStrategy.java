package com.capco.client.domain.service;

import com.capco.client.domain.constants.ClientType;
import com.capco.client.domain.ddd.DomainService;
import com.capco.client.domain.exception.ClientRegistrationException;
import com.capco.client.domain.exception.InvalidClientIdException;
import com.capco.client.domain.model.Client;
import com.capco.client.domain.model.ProfessionalClient;
import com.capco.client.domain.port.inbound.ClientPersistenceStrategy;
import com.capco.client.domain.port.outbound.ClientPersistence;
import com.capco.client.domain.port.outbound.Encrypter;

import java.util.Optional;

@DomainService
public class ProfessionalClientPersistenceStrategy implements ClientPersistenceStrategy {

    private final Encrypter encrypter;
    private final ClientPersistence clientPersistence;

    public ProfessionalClientPersistenceStrategy(ClientPersistence clientPersistence, Encrypter encrypter) {
        this.clientPersistence = clientPersistence;
        this.encrypter = encrypter;
    }

    @Override
    public boolean support(ClientType clientType) {
        return clientType == ClientType.PROFESSIONAL;
    }

    @Override
    public Client registerClients(Client request) {
        ProfessionalClient professionalClient = (ProfessionalClient) request;
        return Optional.ofNullable(professionalClient)
                .filter(this::isValidateClient)
                .map(client -> client.setPassword(encrypter.encrypt(client.password())))
                .map(clientPersistence::saveClient)
                .orElseThrow(() -> new ClientRegistrationException("Error registering professional client"));
    }

    @Override
    public Client updateClientInformation(Long id, Client request) {
        ProfessionalClient existingClientRecord = (ProfessionalClient) clientPersistence.getClientById(id)
                .orElseThrow(() -> new InvalidClientIdException("Client update failed! Client with id: " + id + " is not found"));

        return clientPersistence.saveClient(updateClientRecord(existingClientRecord, (ProfessionalClient) request));
    }

    private boolean isValidateClient(ProfessionalClient professionalClient) {
        return Optional.ofNullable(professionalClient)
                .filter(client -> client.companyName() != null && !client.companyName().isBlank())
                .filter(client -> client.businessRegistrationNumber() != null && !client.businessRegistrationNumber().isBlank())
                .filter(client -> client.annualRevenue() != null)
                .isPresent();
    }

    private Client updateClientRecord(ProfessionalClient existingClientRecord, ProfessionalClient request) {
        return existingClientRecord
                .setCompanyName(request.companyName() != null ? request.companyName() : existingClientRecord.companyName())
                .setVatNumber(request.vatNumber() != null ? request.vatNumber() : existingClientRecord.vatNumber())
                .setBusinessRegistrationNumber(request.businessRegistrationNumber() != null ? request.businessRegistrationNumber() : existingClientRecord.businessRegistrationNumber())
                .setAnnualRevenue(request.annualRevenue() != null ? request.annualRevenue() : existingClientRecord.annualRevenue())
                .setClientType(request.clientType() != null ? request.clientType() : existingClientRecord.clientType())
                .setAddress(request.address() != null ? request.address() : existingClientRecord.address());
    }
}
