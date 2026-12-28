package org.startup.stream.domain.model.vo;

import org.startup.stream.domain.exception.DomainValidationException;

import java.util.UUID;

public record StreamId(UUID value) {

    public StreamId {
        if (value == null) {
            throw new DomainValidationException("Stream id is wrong");
        }
    }

    public static StreamId generate() {
        return new StreamId(UUID.randomUUID());
    }
}
