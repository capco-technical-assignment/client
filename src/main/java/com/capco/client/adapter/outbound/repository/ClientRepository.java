package com.capco.client.adapter.outbound.repository;

import com.capco.client.adapter.outbound.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientRepository extends PagingAndSortingRepository<ClientEntity, Long>, JpaRepository<ClientEntity, Long> {

    Optional<ClientEntity> findByEmail(String email);

    Optional<ClientEntity> findById(Long id);
}
