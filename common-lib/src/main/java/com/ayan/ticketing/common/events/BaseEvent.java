package com.ayan.ticketing.common.events;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

/**
 * Base class for all events flowing through Kafka.
 * Every event carries an id (for idempotency) and a timestamp.
 *
 * The @JsonTypeInfo annotation lets us serialize/deserialize subclasses
 * polymorphically when consumers don't know the exact subtype upfront.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "eventType")
public abstract class BaseEvent {

    private UUID eventId = UUID.randomUUID();
    private Instant occurredAt = Instant.now();
    private String correlationId; // for distributed tracing across services
}
