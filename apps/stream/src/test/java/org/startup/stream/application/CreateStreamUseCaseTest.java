package org.startup.stream.application;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.startup.stream.application.command.CreateStreamCommand;
import org.startup.stream.application.exception.ApplicationValidationException;
import org.startup.stream.application.result.CreateStreamResult;
import org.startup.stream.domain.model.Stream;
import org.startup.stream.domain.repository.StreamRepository;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.springframework.test.util.AssertionErrors.assertTrue;

@ExtendWith(MockitoExtension.class)
class CreateStreamUseCaseTest {

    @Mock
    private StreamRepository streamRepository;

    @InjectMocks
    private CreateStreamUseCase createStreamUseCase;

    @Test
    void execute_whenValidCommand_thenReturnsId() {
        CreateStreamResult result = createStreamUseCase.execute(new CreateStreamCommand("stream", "description"));

        assertTrue("Id is not null", result.id() != null);
    }

    @Test
    void execute_whenValidCommand_thenStreamSaved() {
        createStreamUseCase.execute(new CreateStreamCommand("stream", "description"));

        verify(streamRepository).save(any(Stream.class));
    }

    @Test
    void execute_whenCommandNull_thenThrows() {
        assertThatThrownBy(() -> createStreamUseCase.execute(null))
                .isInstanceOf(ApplicationValidationException.class);
    }

    @Test
    void execute_whenCommandNull_thenNotSaved() {
        assertThatThrownBy(() -> createStreamUseCase.execute(null));

        verify(streamRepository, never()).save(any(Stream.class));
    }
}
