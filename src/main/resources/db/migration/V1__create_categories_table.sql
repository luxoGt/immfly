CREATE TABLE IF NOT EXISTS CATEGORIES
(
    id          UUID PRIMARY KEY NOT NULL,
    name        VARCHAR(255)     NOT NULL,
    parent_id UUID REFERENCES categories,
    create_date_time TIMESTAMP        NOT NULL,
    update_date_time TIMESTAMP        NOT NULL,
    version          INT NOT NULL
);
