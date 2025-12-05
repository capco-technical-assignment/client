package com.capco.client.adapter.outbound.mapper;

import com.capco.client.adapter.outbound.entity.AddressEntity;
import com.capco.client.adapter.outbound.entity.ClientEntity;
import com.capco.client.adapter.outbound.entity.ProfessionalDetails;
import com.capco.client.domain.constants.ClientType;
import com.capco.client.domain.model.Address;
import com.capco.client.domain.model.Client;
import com.capco.client.domain.model.ProfessionalClient;
import org.springframework.stereotype.Component;

@Component
public final class ProfessionalClientEntityMapperStrategy implements ClientEntityMapperStrategy {

    @Override
    public boolean supports(ClientType clientType) {
        return clientType == ClientType.PROFESSIONAL;
    }

    @Override
    public ClientEntity toClientEntity(Client client, AddressEntity address) {
        ProfessionalClient professionalClient = (ProfessionalClient) client;
        return ClientEntity.builder()
                .id(professionalClient.id())
                .clientType(professionalClient.clientType())
                .email(professionalClient.email())
                .password(professionalClient.password())
                .address(address)
                .professionalDetails(
                        ProfessionalDetails.builder()
                                .companyName(professionalClient.companyName())
                                .vatNumber(professionalClient.vatNumber())
                                .businessRegistrationNumber(professionalClient.businessRegistrationNumber())
                                .annualRevenue(professionalClient.annualRevenue())
                                .build()
                )
                .build();
    }

    @Override
    public Client toClient(ClientEntity clientEntity) {
        AddressEntity addressEntity = clientEntity.getAddress();
        Address address = new Address(addressEntity.getId(), addressEntity.getAddressLine1(), addressEntity.getAddressLine2(),
                addressEntity.getStreet(), addressEntity.getCity(), addressEntity.getState(),
                addressEntity.getPostalCode(), addressEntity.getCountry());

        return new ProfessionalClient()
                .setCompanyName(clientEntity.getProfessionalDetails().getCompanyName())
                .setVatNumber(clientEntity.getProfessionalDetails().getVatNumber())
                .setBusinessRegistrationNumber(clientEntity.getProfessionalDetails().getBusinessRegistrationNumber())
                .setAnnualRevenue(clientEntity.getProfessionalDetails().getAnnualRevenue())
                .setId(clientEntity.getId())
                .setClientType(clientEntity.getClientType())
                .setEmail(clientEntity.getEmail())
                .setPassword(clientEntity.getPassword())
                .setAddress(address);
    }
}
