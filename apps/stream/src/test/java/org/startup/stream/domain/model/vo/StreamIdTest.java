package org.startup.stream.domain.model.vo;

import org.junit.jupiter.api.Test;
import org.startup.stream.domain.exception.DomainValidationException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StreamIdTest {

    @Test
    void streamId_whenNull_thenThrows() {
        assertThatThrownBy(() -> new StreamId(null))
                .isInstanceOf(DomainValidationException.class);
    }

    @Test
    void generate_whenCalled_thenValueNotNull() {
        StreamId id = StreamId.generate();

        assertThat(id.value()).isNotNull();
    }

    @Test
    void generate_whenCalledTwice_thenValuesDiffer() {
        StreamId first = StreamId.generate();
        StreamId second = StreamId.generate();

        assertThat(first).isNotEqualTo(second);
    }
}
