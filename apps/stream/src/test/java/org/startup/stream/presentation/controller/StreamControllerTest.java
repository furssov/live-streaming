package org.startup.stream.presentation.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.startup.stream.application.CreateStreamUseCase;
import org.startup.stream.application.GetStreamUseCase;
import org.startup.stream.application.command.CreateStreamCommand;
import org.startup.stream.application.result.CreateStreamResult;
import org.startup.stream.application.result.GetStreamResult;
import org.startup.stream.presentation.controller.request.CreateStreamRequest;
import org.startup.stream.presentation.controller.response.CreateStreamResponse;
import org.startup.stream.presentation.controller.response.GetStreamResponse;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StreamControllerTest {

    @Mock
    private CreateStreamUseCase createStreamUseCase;

    @Mock
    private GetStreamUseCase getStreamUseCase;

    @InjectMocks
    private StreamController streamController;

    @Test
    void create_whenValidRequest_thenStatusIsCreated() {
        when(createStreamUseCase.execute(any(CreateStreamCommand.class)))
                .thenReturn(new CreateStreamResult(UUID.randomUUID()));

        ResponseEntity<CreateStreamResponse> response =
                streamController.create(new CreateStreamRequest("stream", "description"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        verify(createStreamUseCase).execute(any(CreateStreamCommand.class));
    }

    @Test
    void create_whenValidRequest_thenReturnsId() {
        UUID uuid = UUID.randomUUID();
        when(createStreamUseCase.execute(any(CreateStreamCommand.class)))
                .thenReturn(new CreateStreamResult(uuid));

        ResponseEntity<CreateStreamResponse> response =
                streamController.create(new CreateStreamRequest("stream", "description"));

        assertThat(response.getBody().id()).isEqualTo(uuid);
        verify(createStreamUseCase).execute(any(CreateStreamCommand.class));
    }

    @Test
    void getStream_whenCalled_thenReturnsId() {
        UUID uuid = UUID.randomUUID();
        when(getStreamUseCase.execute(any(UUID.class)))
                .thenReturn(new GetStreamResult(uuid, "stream", "description", "IDLE"));

        GetStreamResponse response = streamController.getStream(uuid);

        assertThat(response.id()).isEqualTo(uuid);
        verify(getStreamUseCase).execute(any(UUID.class));
    }

    @Test
    void getStream_whenCalled_thenReturnsName() {
        UUID uuid = UUID.randomUUID();
        when(getStreamUseCase.execute(any(UUID.class)))
                .thenReturn(new GetStreamResult(uuid, "stream", "description", "IDLE"));

        GetStreamResponse response = streamController.getStream(uuid);

        assertThat(response.name()).isEqualTo("stream");
        verify(getStreamUseCase).execute(any(UUID.class));
    }
}
