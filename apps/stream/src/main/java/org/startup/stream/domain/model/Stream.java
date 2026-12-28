package org.startup.stream.domain.model;

import org.startup.stream.domain.exception.DomainValidationException;
import org.startup.stream.domain.exception.StreamStatusTransitionException;
import org.startup.stream.domain.model.enumeration.StreamStatus;
import org.startup.stream.domain.model.vo.StreamDescription;
import org.startup.stream.domain.model.vo.StreamId;
import org.startup.stream.domain.model.vo.StreamName;

public class Stream {
    private final StreamId id;
    private StreamName name;
    private StreamDescription description;
    private StreamStatus status;

    private Stream(StreamId id, StreamStatus status, StreamName name, StreamDescription description) {
        if (id == null) {
            throw new DomainValidationException("Stream id can't be null");
        }
        if (status == null) {
            throw new DomainValidationException("Stream status can't be null");
        }
        if (name == null) {
            throw new DomainValidationException("Stream name can't be null");
        }
        this.id = id;
        this.status = status;
        this.name = name;
        this.description = description;
    }

    public static Stream create(StreamName name, StreamDescription description) {
        return new Stream(StreamId.generate(), StreamStatus.IDLE, name, description);
    }

    public void start() {
        if (StreamStatus.IDLE != this.status) {
            throw new StreamStatusTransitionException(this.status, StreamStatus.LIVE);
        }
        this.status = StreamStatus.LIVE;
    }

    public void end() {
        if (StreamStatus.LIVE != this.status) {
            throw new StreamStatusTransitionException(this.status, StreamStatus.ENDED);
        }
        this.status = StreamStatus.ENDED;
    }

    public static Stream rehydrate(StreamId id, StreamStatus status, StreamName name, StreamDescription description) {
        return new Stream(id, status, name, description);
    }

    public StreamId id() {
        return id;
    }

    public StreamName name() {
        return name;
    }

    public StreamDescription description() {
        return description;
    }

    public StreamStatus status() {
        return status;
    }
}
