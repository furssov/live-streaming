package org.startup.stream.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.startup.stream.application.result.GetStreamResult;
import org.startup.stream.domain.exception.StreamNotFoundException;
import org.startup.stream.domain.model.Stream;
import org.startup.stream.domain.model.vo.StreamId;
import org.startup.stream.domain.repository.StreamRepository;

import java.util.UUID;

@Service
public class GetStreamUseCase {
    private final StreamRepository streamRepository;

    public GetStreamUseCase(StreamRepository streamRepository) {
        this.streamRepository = streamRepository;
    }

    @Transactional(readOnly = true)
    public GetStreamResult execute(UUID id) {
        StreamId streamId = new StreamId(id);
        Stream stream = streamRepository.findById(streamId)
                .orElseThrow(() -> new StreamNotFoundException(streamId));
        return new GetStreamResult(streamId.value(),
                stream.name().value(),
                stream.description() != null ? stream.description().value() : null,
                stream.status().name());
    }
}
