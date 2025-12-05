package com.capco.client.adapter.inbound.model.request;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,          // use name mapping for subtypes
        include = JsonTypeInfo.As.EXISTING_PROPERTY,  // include a discriminator property
        property = "clientType",                    // discriminator field name
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = IndividualClientRequest.class, name = "INDIVIDUAL"),
        @JsonSubTypes.Type(value = ProfessionalClientRequest.class, name = "PROFESSIONAL")
})
public sealed interface ClientRequest
        permits IndividualClientRequest, ProfessionalClientRequest {

    String clientType();
}
