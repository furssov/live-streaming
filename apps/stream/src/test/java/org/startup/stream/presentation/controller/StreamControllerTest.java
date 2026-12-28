package org.startup.stream.presentation.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.startup.stream.application.CreateStreamUseCase;
import org.startup.stream.application.command.CreateStreamCommand;
import org.startup.stream.application.result.CreateStreamResult;
import org.startup.stream.presentation.controller.request.CreateStreamRequest;
import org.startup.stream.presentation.controller.response.CreateStreamResponse;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StreamControllerTest {

    @Mock
    private CreateStreamUseCase createStreamUseCase;

    @InjectMocks
    private StreamController streamController;

    @Test
    void create_whenValidRequest_thenStatusIsCreated() {
        when(createStreamUseCase.execute(any(CreateStreamCommand.class)))
                .thenReturn(new CreateStreamResult("id"));

        ResponseEntity<CreateStreamResponse> response =
                streamController.create(new CreateStreamRequest("stream", "description"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        verify(createStreamUseCase).execute(any(CreateStreamCommand.class));
    }

    @Test
    void create_whenValidRequest_thenReturnsId() {
        when(createStreamUseCase.execute(any(CreateStreamCommand.class)))
                .thenReturn(new CreateStreamResult("id"));

        ResponseEntity<CreateStreamResponse> response =
                streamController.create(new CreateStreamRequest("stream", "description"));

        assertThat(response.getBody().id()).isEqualTo("id");
        verify(createStreamUseCase).execute(any(CreateStreamCommand.class));
    }
}
