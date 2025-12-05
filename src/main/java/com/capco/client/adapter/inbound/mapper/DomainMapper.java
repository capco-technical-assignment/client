package com.capco.client.adapter.inbound.mapper;

import com.capco.client.adapter.inbound.model.request.ClientRequest;
import com.capco.client.adapter.inbound.model.response.SignupResponse;
import com.capco.client.adapter.inbound.model.response.TokenResponse;
import com.capco.client.domain.exception.InvalidClientTypeException;
import com.capco.client.domain.model.Address;
import com.capco.client.domain.model.Client;
import com.capco.client.domain.model.Token;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class DomainMapper {

    private final List<ClientTypeMapperStrategy> clientTypeMapperStrategies;

    public Client toClient(ClientRequest clientRequest) {
        return clientTypeMapperStrategies.stream()
                .filter(strategy -> strategy.supports(clientRequest.clientType()))
                .findFirst()
                .orElseThrow(() -> new InvalidClientTypeException("Client mapping failed! Invalid client type"))
                .toClient(clientRequest);
    }

    public ClientRequest toClientRequest(Client client) {
        return clientTypeMapperStrategies.stream()
                .filter(strategy -> strategy.supports(client.clientType().name()))
                .findFirst()
                .orElseThrow(() -> new InvalidClientTypeException("ClientRequest mapping failed! Invalid client type"))
                .toClientRequest(client);

    }

    public SignupResponse toSignupResponse(Client client) {
        return clientTypeMapperStrategies.stream()
                .filter(strategy -> strategy.supports(client.clientType().name()))
                .findFirst()
                .orElseThrow(() -> new InvalidClientTypeException("SignupResponse mapping failed! Invalid client type"))
                .toSignupResponse(client);
    }

    public TokenResponse toTokenResponse(Token token) {
        return new TokenResponse(
                token.accessToken(),
                token.expiresAt()
        );
    }
}
