package com.capco.client.domain.model;

import com.capco.client.domain.constants.ClientType;

public abstract class Client {
    Long id;
    ClientType clientType;
    String email;
    String password;
    Address address;

    public Long id() {
        return id;
    }

    public Client setId(Long id) {
        this.id = id;
        return this;
    }

    public ClientType clientType() {
        return clientType;
    }

    public Client setClientType(ClientType clientType) {
        this.clientType = clientType;
        return this;
    }

    public String email() {
        return email;
    }

    public Client setEmail(String email) {
        this.email = email;
        return this;
    }

    public String password() {
        return password;
    }

    public Client setPassword(String password) {
        this.password = password;
        return this;
    }

    public Address address() {
        return address;
    }

    public Client setAddress(Address address) {
        this.address = address;
        return this;
    }
}
