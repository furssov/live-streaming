package org.startup.stream.domain.repository;

import org.startup.stream.domain.model.Stream;
import org.startup.stream.domain.model.vo.StreamId;

import java.util.Optional;

public interface StreamRepository {

    Optional<Stream> findById(StreamId streamId);

    void save(Stream stream);
}
