package org.startup.stream.presentation.advice;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.startup.stream.domain.exception.DomainValidationException;
import org.startup.stream.domain.exception.StreamNotFoundException;
import org.startup.stream.domain.exception.StreamStatusTransitionException;
import org.startup.stream.domain.model.enumeration.StreamStatus;
import org.startup.stream.domain.model.vo.StreamId;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class BusinessExceptionsHandlerTest {

    private final BusinessExceptionsHandler handler = new BusinessExceptionsHandler();

    @Test
    void handleValidationException_whenCalled_thenStatusIsBadRequest() {
        ResponseEntity<Map<String, String>> response =
                handler.handleValidationException(new DomainValidationException("invalid"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void handleStatusTransitionException_whenCalled_thenStatusIsConflict() {
        ResponseEntity<Map<String, String>> response =
                handler.handleStatusTransitionException(
                        new StreamStatusTransitionException(StreamStatus.IDLE, StreamStatus.ENDED));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
    }

    @Test
    void handleNotFoundException_whenCalled_thenStatusIsNotFound() {
        ResponseEntity<Map<String, String>> response =
                handler.handleNotFoundException(new StreamNotFoundException(StreamId.generate()));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void handleBadRequest_whenCalled_thenStatusIsBadRequest() {
        ResponseEntity<Map<String, String>> response =
                handler.handleBadRequest(new HttpMessageNotReadableException("malformed", (HttpInputMessage) null));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void handleUnexpectedException_whenCalled_thenStatusIsInternalServerError() {
        ResponseEntity<Map<String, String>> response =
                handler.handleUnexpectedException(new RuntimeException("boom"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @Test
    void handleUnexpectedException_whenCalled_thenBodyIsGeneric() {
        ResponseEntity<Map<String, String>> response =
                handler.handleUnexpectedException(new RuntimeException("boom"));

        assertThat(response.getBody().get("message")).isEqualTo("Internal server error");
    }
}
