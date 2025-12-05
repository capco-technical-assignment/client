package com.capco.client.adapter.inbound.mapper;

import com.capco.client.adapter.inbound.model.request.ClientRequest;
import com.capco.client.adapter.inbound.model.response.SignupResponse;
import com.capco.client.domain.model.Client;

public interface ClientTypeMapperStrategy {

    boolean supports(String clientType);

    Client toClient(ClientRequest clientRequest);

    ClientRequest toClientRequest(Client client);

    SignupResponse toSignupResponse(Client client);
}
