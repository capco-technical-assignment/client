package com.capco.client.adapter.outbound.mapper;

import com.capco.client.adapter.outbound.entity.AddressEntity;
import com.capco.client.adapter.outbound.entity.ClientEntity;
import com.capco.client.domain.exception.InvalidClientTypeException;
import com.capco.client.domain.model.Address;
import com.capco.client.domain.model.Client;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class ClientEntityMapper {

    private final List<ClientEntityMapperStrategy> clientEntityMapperStrategies;


    public ClientEntity toClientEntity(Client client, AddressEntity address) {
        return clientEntityMapperStrategies.stream()
                .filter(strategy -> strategy.supports(client.clientType()))
                .findFirst()
                .orElseThrow(() -> new InvalidClientTypeException("ClientEntity mapping failed! Invalid client type"))
                .toClientEntity(client, address);
    }

    public Client toClient(ClientEntity clientEntity) {
        return clientEntityMapperStrategies.stream()
                .filter(strategy -> strategy.supports(clientEntity.getClientType()))
                .findFirst()
                .orElseThrow(() -> new InvalidClientTypeException("Client mapping failed! Invalid client type"))
                .toClient(clientEntity);
    }
}
