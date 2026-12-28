package org.startup.stream.infrastructure.db;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.startup.stream.domain.model.Stream;
import org.startup.stream.domain.model.enumeration.StreamStatus;
import org.startup.stream.domain.model.vo.StreamDescription;
import org.startup.stream.domain.model.vo.StreamId;
import org.startup.stream.domain.model.vo.StreamName;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StreamDataMapperTest {

    @Mock
    private NamedParameterJdbcTemplate jdbcTemplate;

    @InjectMocks
    private StreamDataMapper streamDataMapper;

    private static Stream stream() {
        return Stream.rehydrate(StreamId.generate(), StreamStatus.IDLE,
                new StreamName("stream"), new StreamDescription("description"));
    }

    @Test
    void findById_whenRowExists_thenReturnsStream() {
        Stream stream = stream();
        when(jdbcTemplate.query(anyString(), any(SqlParameterSource.class), any(RowMapper.class)))
                .thenReturn(List.of(stream));

        Optional<Stream> result = streamDataMapper.findById(stream.id());

        assertThat(result).contains(stream);
        verify(jdbcTemplate).query(anyString(), any(SqlParameterSource.class), any(RowMapper.class));
    }

    @Test
    void findById_whenNoRow_thenReturnsEmpty() {
        when(jdbcTemplate.query(anyString(), any(SqlParameterSource.class), any(RowMapper.class)))
                .thenReturn(List.of());

        Optional<Stream> result = streamDataMapper.findById(StreamId.generate());

        assertThat(result).isEmpty();
        verify(jdbcTemplate).query(anyString(), any(SqlParameterSource.class), any(RowMapper.class));
    }

    @Test
    void save_whenCalled_thenJdbcUpdateInvoked() {
        streamDataMapper.save(stream());

        verify(jdbcTemplate).update(anyString(), any(SqlParameterSource.class));
    }
}
