package com.capco.client.domain.model;

public final class IndividualClient extends Client {
    String firstName;
    String lastName;

    public String firstName() {
        return firstName;
    }

    public IndividualClient setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public String lastName() {
        return lastName;
    }

    public IndividualClient setLastName(String lastName) {
        this.lastName = lastName;
        return this;
    }
}
