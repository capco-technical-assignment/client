package com.capco.client.adapter.inbound.controller;

import com.capco.client.adapter.inbound.mapper.DomainMapper;
import com.capco.client.adapter.inbound.model.request.ClientRequest;
import com.capco.client.adapter.inbound.model.response.ClientTypeResponse;
import com.capco.client.adapter.inbound.model.response.SignupResponse;
import com.capco.client.domain.model.PageDetails;
import com.capco.client.domain.port.inbound.ClientService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping("client")
public class ClientController {

    private final ClientService clientService;
    private final DomainMapper domainMapper;

    @PutMapping("update")
    public ResponseEntity<ClientRequest> updateClient(@RequestParam("clientId") final Long clientId,
                                                       @RequestBody final ClientRequest clientRequest) {
        return Optional.ofNullable(clientRequest)
                .map(domainMapper::toClient)
                .map(client -> clientService.updateClientInformation(clientId, client))
                .map(domainMapper::toClientRequest)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }

    @GetMapping
    public ResponseEntity<ClientRequest> getClientInformationById(@RequestParam("clientId") final Long clientId) {
        return Optional.ofNullable(clientId)
                .map(clientService::getClientById)
                .map(domainMapper::toClientRequest)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("email")
    public ResponseEntity<ClientRequest> getClientInformationByEmail(@RequestParam("email") final String clientEmail) {
        return Optional.ofNullable(clientEmail)
                .filter(email -> !email.isBlank())
                .map(clientService::getClientByEmail)
                .map(domainMapper::toClientRequest)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("all")
    public ResponseEntity<List<SignupResponse>> getAllClients(@RequestParam("pageNumber") final Integer pageNumber,
                                                              @RequestParam("pageSize") final Integer pageSize) {
        PageDetails pageDetails = new PageDetails(pageNumber, pageSize);
        List<SignupResponse> clients = clientService.getClients(pageDetails)
                .stream()
                .map(domainMapper::toSignupResponse)
                .toList();
        return clients.isEmpty()
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(clients);
    }

    @GetMapping("type")
    public ResponseEntity<ClientTypeResponse> getClientType() {
        List<String> clientTypes = clientService.getClientTypes();
        return !clientTypes.isEmpty()
                ? ResponseEntity.ok(new ClientTypeResponse(clientTypes))
                : ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<SignupResponse> deleteClient(@RequestParam("clientId") final Long clientId) {
        return Optional.ofNullable(clientId)
                .map(clientService::deleteClientById)
                .map(domainMapper::toSignupResponse)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
