package org.startup.stream.domain.model;

import org.junit.jupiter.api.Test;
import org.startup.stream.domain.exception.DomainValidationException;
import org.startup.stream.domain.exception.StreamStatusTransitionException;
import org.startup.stream.domain.model.enumeration.StreamStatus;
import org.startup.stream.domain.model.vo.StreamDescription;
import org.startup.stream.domain.model.vo.StreamId;
import org.startup.stream.domain.model.vo.StreamName;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StreamTest {

    private static StreamName name() {
        return new StreamName("stream");
    }

    private static StreamDescription description() {
        return new StreamDescription("description");
    }

    @Test
    void create_whenValid_thenStatusIsIdle() {
        Stream stream = Stream.create(name(), description());

        assertThat(stream.status()).isEqualTo(StreamStatus.IDLE);
    }

    @Test
    void create_whenValid_thenIdGenerated() {
        Stream stream = Stream.create(name(), description());

        assertThat(stream.id()).isNotNull();
    }

    @Test
    void create_whenNameNull_thenThrows() {
        assertThatThrownBy(() -> Stream.create(null, description()))
                .isInstanceOf(DomainValidationException.class);
    }

    @Test
    void start_whenIdle_thenStatusIsLive() {
        Stream stream = Stream.create(name(), description());

        stream.start();

        assertThat(stream.status()).isEqualTo(StreamStatus.LIVE);
    }

    @Test
    void start_whenAlreadyLive_thenThrows() {
        Stream stream = Stream.create(name(), description());
        stream.start();

        assertThatThrownBy(stream::start)
                .isInstanceOf(StreamStatusTransitionException.class);
    }

    @Test
    void start_whenEnded_thenThrows() {
        Stream stream = Stream.create(name(), description());
        stream.start();
        stream.end();

        assertThatThrownBy(stream::start)
                .isInstanceOf(StreamStatusTransitionException.class);
    }

    @Test
    void end_whenLive_thenStatusIsEnded() {
        Stream stream = Stream.create(name(), description());
        stream.start();

        stream.end();

        assertThat(stream.status()).isEqualTo(StreamStatus.ENDED);
    }

    @Test
    void end_whenIdle_thenThrows() {
        Stream stream = Stream.create(name(), description());

        assertThatThrownBy(stream::end)
                .isInstanceOf(StreamStatusTransitionException.class);
    }

    @Test
    void end_whenAlreadyEnded_thenThrows() {
        Stream stream = Stream.create(name(), description());
        stream.start();
        stream.end();

        assertThatThrownBy(stream::end)
                .isInstanceOf(StreamStatusTransitionException.class);
    }

    @Test
    void rehydrate_whenEndedStatus_thenStatusPreserved() {
        Stream stream = Stream.rehydrate(StreamId.generate(), StreamStatus.ENDED, name(), description());

        assertThat(stream.status()).isEqualTo(StreamStatus.ENDED);
    }

    @Test
    void rehydrate_whenIdNull_thenThrows() {
        assertThatThrownBy(() -> Stream.rehydrate(null, StreamStatus.IDLE, name(), description()))
                .isInstanceOf(DomainValidationException.class);
    }
}
