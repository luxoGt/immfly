CREATE TABLE IF NOT EXISTS ORDERS
(
    id                  UUID PRIMARY KEY    NOT NULL,
    status              VARCHAR(10)        NOT NULL,
    email               VARCHAR(255),
    seat_letter         VARCHAR(10)         NOT NULL,
    seat_number         VARCHAR(10)         NOT NULL,
    price_currency      VARCHAR(10),
    total_price         DECIMAL,
    card_token          VARCHAR(255),
    payment_id          UUID,
    payment_status      VARCHAR(10),
    payment_date        TIMESTAMP,
    payment_gateway     VARCHAR(255),
    products            TEXT,
    create_date_time    TIMESTAMP           NOT NULL,
    update_date_time    TIMESTAMP           NOT NULL,
    version             INT
);
