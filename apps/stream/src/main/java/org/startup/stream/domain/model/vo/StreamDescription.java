package org.startup.stream.domain.model.vo;

import org.startup.stream.domain.exception.DomainValidationException;

public record StreamDescription(String value) {

    public StreamDescription {
        if (value != null && (value.isBlank() || value.length() > 255)) {
            throw new DomainValidationException("Stream description is wrong");
        }
    }
}
