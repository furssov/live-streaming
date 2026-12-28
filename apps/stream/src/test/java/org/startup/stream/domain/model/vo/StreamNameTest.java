package org.startup.stream.domain.model.vo;

import org.junit.jupiter.api.Test;
import org.startup.stream.domain.exception.DomainValidationException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StreamNameTest {

    @Test
    void streamName_whenValid_thenValueStored() {
        StreamName name = new StreamName("stream");

        assertThat(name.value()).isEqualTo("stream");
    }

    @Test
    void streamName_whenNull_thenThrows() {
        assertThatThrownBy(() -> new StreamName(null))
                .isInstanceOf(DomainValidationException.class);
    }

    @Test
    void streamName_whenBlank_thenThrows() {
        assertThatThrownBy(() -> new StreamName("  "))
                .isInstanceOf(DomainValidationException.class);
    }

    @Test
    void streamName_whenTooLong_thenThrows() {
        assertThatThrownBy(() -> new StreamName("a".repeat(101)))
                .isInstanceOf(DomainValidationException.class);
    }
}
