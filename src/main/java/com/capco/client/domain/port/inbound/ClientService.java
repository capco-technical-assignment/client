package com.capco.client.domain.port.inbound;

import com.capco.client.domain.model.Client;
import com.capco.client.domain.model.PageDetails;

import java.util.List;

public interface ClientService {

    Client updateClientInformation(Long id, Client request);

    Client getClientById(Long id);

    Client getClientByEmail(String email);

    List<Client> getClients(PageDetails pageDetails);

    Client deleteClientById(Long id);

    List<String> getClientTypes();
}
