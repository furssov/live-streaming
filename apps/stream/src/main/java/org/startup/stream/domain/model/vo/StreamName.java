package org.startup.stream.domain.model.vo;

import org.startup.stream.domain.exception.DomainValidationException;

public record StreamName(String value) {

    public StreamName {
        if (value == null || value.isBlank() || value.length() > 100) {
            throw new DomainValidationException("Stream name is wrong");
        }
    }
}
