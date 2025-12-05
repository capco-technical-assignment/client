package com.capco.client.adapter.outbound.mapper;

import com.capco.client.adapter.outbound.entity.AddressEntity;
import com.capco.client.domain.model.Address;
import org.springframework.stereotype.Component;

@Component
public class AddressEntityMapper {
    public AddressEntity toAddressEntity(Address address) {
        return AddressEntity.builder()
                .id(address.id())
                .addressLine1(address.addressLine1())
                .addressLine2(address.addressLine2())
                .street(address.street())
                .city(address.city())
                .state(address.state())
                .postalCode(address.postalCode())
                .country(address.country())
                .build();
    }

    public Address toAddress(AddressEntity addressEntity) {
        return new Address(
                addressEntity.getId(),
                addressEntity.getAddressLine1(),
                addressEntity.getAddressLine2(),
                addressEntity.getStreet(),
                addressEntity.getCity(),
                addressEntity.getState(),
                addressEntity.getPostalCode(),
                addressEntity.getCountry()
        );
    }
}
