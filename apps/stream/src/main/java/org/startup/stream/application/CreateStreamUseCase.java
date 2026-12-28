package org.startup.stream.application;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.startup.stream.application.command.CreateStreamCommand;
import org.startup.stream.application.exception.ApplicationValidationException;
import org.startup.stream.application.result.CreateStreamResult;
import org.startup.stream.domain.model.Stream;
import org.startup.stream.domain.model.vo.StreamDescription;
import org.startup.stream.domain.model.vo.StreamId;
import org.startup.stream.domain.model.vo.StreamName;
import org.startup.stream.domain.repository.StreamRepository;

@Service
public class CreateStreamUseCase {
    private static final Logger log = LoggerFactory.getLogger(CreateStreamUseCase.class);

    private final StreamRepository streamRepository;

    public CreateStreamUseCase(StreamRepository streamRepository) {
        this.streamRepository = streamRepository;
    }

    @Transactional
    public CreateStreamResult execute(CreateStreamCommand command) {
        if (command == null) {
            throw new ApplicationValidationException("Create stream command can't be null");
        }
        Stream stream = Stream.create(new StreamName(command.name()), new StreamDescription(command.description()));
        streamRepository.save(stream);
        StreamId id = stream.id();
        log.info("[CreateStreamUseCase]: New stream created: {}", id);
        return new CreateStreamResult(id.value().toString());
    }
}
