package com.capco.client.domain.port.inbound;

import com.capco.client.domain.constants.ClientType;
import com.capco.client.domain.model.Client;

public interface ClientPersistenceStrategy {

    boolean support(ClientType clientType);

    Client registerClients(Client request);

    Client updateClientInformation(Long id, Client request);
}
