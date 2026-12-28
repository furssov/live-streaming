package org.startup.stream.domain.model.vo;

import org.junit.jupiter.api.Test;
import org.startup.stream.domain.exception.DomainValidationException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StreamDescriptionTest {

    @Test
    void streamDescription_whenValid_thenValueStored() {
        StreamDescription description = new StreamDescription("text");

        assertThat(description.value()).isEqualTo("text");
    }

    @Test
    void streamDescription_whenNull_thenValueIsNull() {
        StreamDescription description = new StreamDescription(null);

        assertThat(description.value()).isNull();
    }

    @Test
    void streamDescription_whenBlank_thenThrows() {
        assertThatThrownBy(() -> new StreamDescription(" "))
                .isInstanceOf(DomainValidationException.class);
    }

    @Test
    void streamDescription_whenTooLong_thenThrows() {
        assertThatThrownBy(() -> new StreamDescription("a".repeat(256)))
                .isInstanceOf(DomainValidationException.class);
    }
}
