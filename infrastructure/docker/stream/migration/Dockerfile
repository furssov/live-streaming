FROM flyway/flyway:11-alpine

ARG scripts_source

COPY ${scripts_source} /flyway/sql

USER nobody

ENTRYPOINT ["flyway", "migrate"]