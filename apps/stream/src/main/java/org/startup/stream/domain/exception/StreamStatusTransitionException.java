package org.startup.stream.domain.exception;

import org.startup.stream.domain.model.enumeration.StreamStatus;

public class StreamStatusTransitionException extends DomainException {

    public StreamStatusTransitionException(StreamStatus currentStatus, StreamStatus desiredStatus) {
        super("Cannot transition stream from " + currentStatus + " to " + desiredStatus);
    }
}
