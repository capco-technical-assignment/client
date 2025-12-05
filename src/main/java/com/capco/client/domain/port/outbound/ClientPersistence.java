package com.capco.client.domain.port.outbound;

import com.capco.client.domain.model.Client;
import com.capco.client.domain.model.PageDetails;

import java.util.List;
import java.util.Optional;

public interface ClientPersistence {

    Client saveClient(Client client);

    Optional<Client> updateClient(Client client);

    Optional<Client> getClientById(Long id);

    Optional<Client> getClientByEmail(String email);

    List<Client> getClientList(PageDetails pageDetails);

    void deleteClient(Client client);
}
