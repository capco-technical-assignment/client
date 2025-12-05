package com.capco.client.adapter.outbound.mapper;

import com.capco.client.adapter.outbound.entity.AddressEntity;
import com.capco.client.adapter.outbound.entity.ClientEntity;
import com.capco.client.adapter.outbound.entity.IndividualDetails;
import com.capco.client.domain.constants.ClientType;
import com.capco.client.domain.model.Address;
import com.capco.client.domain.model.Client;
import com.capco.client.domain.model.IndividualClient;
import org.springframework.stereotype.Component;

@Component
public final class IndividualClientEntityMapperStrategy implements ClientEntityMapperStrategy{

    @Override
    public boolean supports(ClientType clientType) {
        return clientType == ClientType.INDIVIDUAL;
    }

    @Override
    public ClientEntity toClientEntity(Client client, AddressEntity address) {
        IndividualClient individualClient = (IndividualClient) client;
        return ClientEntity.builder()
                .id(individualClient.id())
                .clientType(individualClient.clientType())
                .email(individualClient.email())
                .password(individualClient.password())
                .address(address)
                .individualDetails(
                        IndividualDetails.builder()
                                .firstName(individualClient.firstName())
                                .lastName(individualClient.lastName())
                                .build()
                )
                .build();
    }

    @Override
    public Client toClient(ClientEntity clientEntity) {
        AddressEntity addressEntity = clientEntity.getAddress();
        Address address = new Address(addressEntity.getId(), addressEntity.getAddressLine1(), addressEntity.getAddressLine2(),
                addressEntity.getStreet(), addressEntity.getCity(), addressEntity.getState(),
                addressEntity.getPostalCode(), addressEntity.getCountry());

        return new IndividualClient()
                .setFirstName(clientEntity.getIndividualDetails().getFirstName())
                .setLastName(clientEntity.getIndividualDetails().getLastName())
                .setId(clientEntity.getId())
                .setClientType(clientEntity.getClientType())
                .setEmail(clientEntity.getEmail())
                .setPassword(clientEntity.getPassword())
                .setAddress(address);


    }
}
