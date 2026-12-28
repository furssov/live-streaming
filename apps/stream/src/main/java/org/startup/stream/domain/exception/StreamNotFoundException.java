package org.startup.stream.domain.exception;

import org.startup.stream.domain.model.vo.StreamId;

public class StreamNotFoundException extends DomainException {

    public StreamNotFoundException(StreamId id) {
        super("Stream " + id.value() + " is not found");
    }
}
