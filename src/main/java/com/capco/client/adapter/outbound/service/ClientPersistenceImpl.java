package com.capco.client.adapter.outbound.service;

import com.capco.client.adapter.outbound.entity.AddressEntity;
import com.capco.client.adapter.outbound.mapper.AddressEntityMapper;
import com.capco.client.adapter.outbound.mapper.ClientEntityMapper;
import com.capco.client.adapter.outbound.repository.ClientRepository;
import com.capco.client.domain.model.Client;
import com.capco.client.domain.model.PageDetails;
import com.capco.client.domain.port.outbound.ClientPersistence;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class ClientPersistenceImpl implements ClientPersistence {

    private final ClientRepository clientRepository;
    private final ClientEntityMapper clientEntityMapper;
    private final AddressEntityMapper addressEntityMapper;

    @Override
    public Client saveClient(Client client) {
        return Optional.ofNullable(client)
                .map(request -> {
                    AddressEntity address = addressEntityMapper.toAddressEntity(request.address());
                    return clientEntityMapper.toClientEntity(client, address);
                })
                .map(clientRepository::save)
                .map(clientEntityMapper::toClient)
                .orElse(null);
    }

    @Override
    public Optional<Client> updateClient(Client client) {
        return persistClient(client);
    }

    @Override
    public Optional<Client> getClientById(Long id) {
        return clientRepository.findById(id)
                .map(clientEntityMapper::toClient);
    }

    @Override
    public Optional<Client> getClientByEmail(String email) {
        return clientRepository.findByEmail(email)
                .map(clientEntityMapper::toClient);
    }

    @Override
    public List<Client> getClientList(PageDetails pageDetails) {
        return Optional.ofNullable(pageDetails)
                .map(pageDetail -> Pageable.ofSize(pageDetail.pageSize()).withPage(pageDetail.pageNumber()))
                .map(pageable -> clientRepository.findAll(pageable).getContent())
                .stream()
                .flatMap(List::stream)
                .map(clientEntityMapper::toClient)
                .toList();
    }

    @Override
    public void deleteClient(Client client) {
        Optional.ofNullable(client)
                .ifPresent(clientToRemove ->  clientRepository.deleteById(clientToRemove.id()));

    }

    private Optional<Client> persistClient(Client client) {
        return Optional.ofNullable(client)
                .map(request -> {
                    AddressEntity address = addressEntityMapper.toAddressEntity(request.address());
                    return clientEntityMapper.toClientEntity(client, address);
                })
                .map(clientRepository::save)
                .map(clientEntityMapper::toClient);
    }
}
