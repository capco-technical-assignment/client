package com.capco.client.adapter.outbound.service;

import com.capco.client.domain.exception.JwtTokenGenerationException;
import com.capco.client.domain.model.Client;
import com.capco.client.domain.model.Token;
import com.capco.client.domain.port.outbound.Encrypter;
import com.nimbusds.jose.JOSEObjectType;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.security.interfaces.RSAPrivateKey;
import java.time.Instant;
import java.util.Date;
import java.util.List;

import static com.capco.client.domain.constants.AppConstants.*;

@Component
@AllArgsConstructor
public class EncrypterImpl implements Encrypter {

    private final RSAPrivateKey privateKey;
    private final PasswordEncoder passwordEncoder;

    @Override
    public String encrypt(String plainPassword) {
        return passwordEncoder.encode(plainPassword);
    }

    @Override
    public Boolean matches(String plainPassword, String encryptedPassword) {
        return passwordEncoder.matches(plainPassword, encryptedPassword);
    }

    @Override
    public Token generateToken(Client client, List<String> roles) {
        Instant now = Instant.now();
        Instant expiry = now.plusSeconds(TOKEN_EXPIRY_IN_SEC);
        JWTClaimsSet claims = generateClaims(client.email(), client.clientType().name(), roles, now, expiry);
        try {
            JWSHeader header = new JWSHeader.Builder(JWSAlgorithm.RS256).type(JOSEObjectType.JWT).build();
            SignedJWT signedJWT = new SignedJWT(header, claims);
            signedJWT.sign(new RSASSASigner(privateKey));
            String token = signedJWT.serialize();
            return new Token(token, expiry.getEpochSecond());
        } catch (Exception e) {
            throw new JwtTokenGenerationException("Error generating token", e);
        }
    }

    private JWTClaimsSet generateClaims(String username, String clientType, List<String> roles, Instant issueTime, Instant expirationTime) {
        return new JWTClaimsSet.Builder()
                .subject(username)
                .issuer(TOKEN_ISSUER)
                .audience(TOKEN_ISSUER)
                .issueTime(Date.from(issueTime))
                .expirationTime(Date.from(expirationTime))
                .claim(TOKEN_CLAIM_ROLE, roles)
                .claim(TOKEN_CLAIM_TYPE, clientType)
                .build();
    }
}
