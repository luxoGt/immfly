CREATE TABLE IF NOT EXISTS PRODUCTS
(
    id               UUID PRIMARY KEY NOT NULL,
    name             VARCHAR(255)     NOT NULL,
    category_id      UUID             NOT NULL REFERENCES categories,
    image_url        VARCHAR          NOT NULL,
    stock            INT,
    price_currency   VARCHAR(10),
    price_amount     DECIMAL,
    create_date_time TIMESTAMP        NOT NULL,
    update_date_time TIMESTAMP        NOT NULL,
    version          INT              NOT NULL
);
