package com.capco.client.domain.service;

import com.capco.client.domain.constants.ClientType;
import com.capco.client.domain.ddd.DomainService;
import com.capco.client.domain.exception.InvalidClientIdException;
import com.capco.client.domain.exception.InvalidClientTypeException;
import com.capco.client.domain.model.Client;
import com.capco.client.domain.model.PageDetails;
import com.capco.client.domain.model.Token;
import com.capco.client.domain.port.inbound.AuthService;
import com.capco.client.domain.port.inbound.ClientPersistenceStrategy;
import com.capco.client.domain.port.inbound.ClientService;
import com.capco.client.domain.port.outbound.ClientPersistence;
import com.capco.client.domain.port.outbound.Encrypter;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static com.capco.client.domain.constants.AppConstants.USER_ROLE;

@DomainService
public class ClientServiceImpl implements AuthService, ClientService {

    private final Encrypter encrypter;
    private final ClientPersistence clientPersistence;
    private final List<ClientPersistenceStrategy> clientPersistenceStrategy;

    public ClientServiceImpl(ClientPersistence clientPersistence, Encrypter encrypter, List<ClientPersistenceStrategy> clientPersistenceStrategy) {
        this.clientPersistence = clientPersistence;
        this.encrypter = encrypter;
        this.clientPersistenceStrategy = clientPersistenceStrategy;
    }

    @Override
    public Optional<Token> authenticate(String email, String password) {
        return clientPersistence.getClientByEmail(email)
                .filter(client -> encrypter.matches(password, client.password()))
                .map(client -> encrypter.generateToken(client, List.of(USER_ROLE)));
    }

    @Override
    public Client registerClient(Client request) {
        return clientPersistenceStrategy.stream()
                .filter(strategy -> strategy.support(request.clientType()))
                .findFirst()
                .orElseThrow(() -> new InvalidClientTypeException("Client registration failed! Invalid client type"))
                .registerClients(request);
    }

    @Override
    public Client updateClientInformation(Long id, Client request) {
        return clientPersistenceStrategy.stream()
                .filter(strategy -> strategy.support(request.clientType()))
                .findFirst()
                .orElseThrow(() -> new InvalidClientTypeException("Client updated failed! Invalid client type"))
                .updateClientInformation(id, request);
    }

    @Override
    public Client getClientById(Long id) {
        return clientPersistence.getClientById(id)
                .orElseThrow(() -> new InvalidClientIdException("Client with id: " + id + " is not found"));
    }

    @Override
    public Client getClientByEmail(String email) {
        return clientPersistence.getClientByEmail(email)
                .orElseThrow(() -> new InvalidClientIdException("Client with email: " + email + " is not found"));
    }

    @Override
    public List<Client> getClients(PageDetails pageDetails) {
        return clientPersistence.getClientList(pageDetails);
    }

    @Override
    public Client deleteClientById(Long id) {
        Client existingClientRecord = clientPersistence.getClientById(id)
                .orElseThrow(() -> new InvalidClientIdException("Client deletion failed! Client with id: " + id + " is not found"));
        clientPersistence.deleteClient(existingClientRecord);
        return existingClientRecord;
    }

    @Override
    public List<String> getClientTypes() {
        return Arrays.stream(ClientType.values())
                .map(Enum::name)
                .toList();
    }
}
