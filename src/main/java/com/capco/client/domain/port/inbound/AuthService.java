package com.capco.client.domain.port.inbound;

import com.capco.client.domain.model.Client;
import com.capco.client.domain.model.Token;

import java.util.Optional;

public interface AuthService {

    Optional<Token> authenticate(String email, String password);

    Client registerClient(Client request);
}
