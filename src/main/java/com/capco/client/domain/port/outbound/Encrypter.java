package com.capco.client.domain.port.outbound;

import com.capco.client.domain.model.Client;
import com.capco.client.domain.model.Token;

import java.util.List;

public interface Encrypter {

    String encrypt(String plainPassword);

    Boolean matches(String plainPassword, String encryptedPassword);

    Token generateToken(Client client, List<String> roles);
}
