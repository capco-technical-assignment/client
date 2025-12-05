package com.capco.client.adapter.inbound.controller;

import com.capco.client.adapter.inbound.mapper.DomainMapper;
import com.capco.client.adapter.inbound.model.request.LoginRequest;
import com.capco.client.adapter.inbound.model.request.ClientRequest;
import com.capco.client.adapter.inbound.model.response.SignupResponse;
import com.capco.client.adapter.inbound.model.response.TokenResponse;
import com.capco.client.domain.port.inbound.AuthService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("auth")
@AllArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final DomainMapper domainMapper;

    @PostMapping("login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest request) {
        return authService.authenticate(request.username(), request.password())
                .map(domainMapper::toTokenResponse)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.BAD_REQUEST).build());
    }

    @PostMapping("signup")
    public ResponseEntity<SignupResponse> singupClient(@RequestBody ClientRequest request) {
        return Optional.ofNullable(request)
                .map(domainMapper::toClient)
                .map(authService::registerClient)
                .map(domainMapper::toSignupResponse)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.BAD_REQUEST).build());
    }
}
