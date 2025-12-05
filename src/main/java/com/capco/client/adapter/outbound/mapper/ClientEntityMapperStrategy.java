package com.capco.client.adapter.outbound.mapper;

import com.capco.client.adapter.outbound.entity.AddressEntity;
import com.capco.client.adapter.outbound.entity.ClientEntity;
import com.capco.client.domain.constants.ClientType;
import com.capco.client.domain.model.Client;

public sealed interface ClientEntityMapperStrategy permits IndividualClientEntityMapperStrategy, ProfessionalClientEntityMapperStrategy{

    boolean supports(ClientType clientType);

    ClientEntity toClientEntity(Client client, AddressEntity address);

    Client toClient(ClientEntity clientEntity);
}
