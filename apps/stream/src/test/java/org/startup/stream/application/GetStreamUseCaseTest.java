package org.startup.stream.application;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.startup.stream.application.result.GetStreamResult;
import org.startup.stream.domain.exception.StreamNotFoundException;
import org.startup.stream.domain.model.Stream;
import org.startup.stream.domain.model.enumeration.StreamStatus;
import org.startup.stream.domain.model.vo.StreamDescription;
import org.startup.stream.domain.model.vo.StreamId;
import org.startup.stream.domain.model.vo.StreamName;
import org.startup.stream.domain.repository.StreamRepository;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetStreamUseCaseTest {

    @Mock
    private StreamRepository streamRepository;

    @InjectMocks
    private GetStreamUseCase getStreamUseCase;

    private static Stream stream(UUID id) {
        return Stream.rehydrate(new StreamId(id), StreamStatus.LIVE,
                new StreamName("stream"), new StreamDescription("description"));
    }

    @Test
    void execute_whenStreamExists_thenReturnsId() {
        UUID id = UUID.randomUUID();
        when(streamRepository.findById(any(StreamId.class))).thenReturn(Optional.of(stream(id)));

        GetStreamResult result = getStreamUseCase.execute(id);

        assertThat(result.id()).isEqualTo(id);
        verify(streamRepository).findById(any(StreamId.class));
    }

    @Test
    void execute_whenStreamExists_thenReturnsStatus() {
        UUID id = UUID.randomUUID();
        when(streamRepository.findById(any(StreamId.class))).thenReturn(Optional.of(stream(id)));

        GetStreamResult result = getStreamUseCase.execute(id);

        assertThat(result.status()).isEqualTo("LIVE");
        verify(streamRepository).findById(any(StreamId.class));
    }

    @Test
    void execute_whenStreamNotFound_thenThrows() {
        when(streamRepository.findById(any(StreamId.class))).thenReturn(Optional.empty());

        assertThatThrownBy(() -> getStreamUseCase.execute(UUID.randomUUID()))
                .isInstanceOf(StreamNotFoundException.class);
        verify(streamRepository).findById(any(StreamId.class));
    }
}
