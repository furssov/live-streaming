CREATE TABLE stream (
    id          UUID PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    status      VARCHAR(30)  NOT NULL
);