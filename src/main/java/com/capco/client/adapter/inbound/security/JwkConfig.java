package com.capco.client.adapter.inbound.security;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.UUID;

@Configuration
public class JwkConfig {

    @Bean("keyPair")
    public KeyPair keyPair() throws Exception{
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);
        return keyPairGenerator.generateKeyPair();
    }

    @Bean("rsaPublicKey")
    @DependsOn("keyPair")
    public RSAPublicKey rsaPublicKey(KeyPair keyPair) {
        return (RSAPublicKey) keyPair.getPublic();
    }

    @Bean("rsaPrivateKey")
    @DependsOn("keyPair")
    public RSAPrivateKey rsaPrivateKey(KeyPair keyPair) {
        return (RSAPrivateKey) keyPair.getPrivate();
    }

    @Bean("rsaJwk")
    @DependsOn({"rsaPublicKey", "rsaPrivateKey"})
    public RSAKey rsaJwk(RSAPublicKey rsaPublicKey, RSAPrivateKey rsaPrivateKey) {
        return new RSAKey.Builder(rsaPublicKey)
                .privateKey(rsaPrivateKey)
                .keyID(UUID.randomUUID().toString())
                .build();
    }

    @Bean("jwkProvider")
    @DependsOn("rsaJwk")
    public JWKSet jwkProvider(RSAKey rsaJwk) {
        return new JWKSet(rsaJwk);
    }
}
