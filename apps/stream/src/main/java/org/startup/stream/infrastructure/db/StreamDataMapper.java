package org.startup.stream.infrastructure.db;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;
import org.startup.stream.domain.model.Stream;
import org.startup.stream.domain.model.enumeration.StreamStatus;
import org.startup.stream.domain.model.vo.StreamDescription;
import org.startup.stream.domain.model.vo.StreamId;
import org.startup.stream.domain.model.vo.StreamName;
import org.startup.stream.domain.repository.StreamRepository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class StreamDataMapper implements StreamRepository {
    private final NamedParameterJdbcTemplate jdbcTemplate;
    private final RowMapper<Stream> rowMapper = (rs, rowNum) -> Stream.rehydrate(
            new StreamId(rs.getObject("id", UUID.class)),
            StreamStatus.valueOf(rs.getString("status")),
            new StreamName(rs.getString("name")),
            new StreamDescription(rs.getString("description"))
    );

    public StreamDataMapper(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Optional<Stream> findById(StreamId streamId) {
        String sql = "select id, name, description, status from stream where id = :streamId";
        SqlParameterSource params = new MapSqlParameterSource("streamId", streamId.value());
        return jdbcTemplate.query(sql, params, rowMapper).stream().findFirst();
    }

    @Override
    public void save(Stream stream) {
        String sql = """
                insert into stream (id, name, description, status)
                values (:id, :name, :description, :status)
                on conflict (id) do update set
                    name = excluded.name,
                    description = excluded.description,
                    status = excluded.status
                where stream.name is distinct from excluded.name
                   or stream.description is distinct from excluded.description
                   or stream.status is distinct from excluded.status
                """;
        SqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", stream.id().value())
                .addValue("name", stream.name().value())
                .addValue("description",
                        stream.description() == null ? null : stream.description().value())
                .addValue("status", stream.status().name());
        jdbcTemplate.update(sql, params);
    }
}