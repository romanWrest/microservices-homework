-- liquibase formatted sql

-- changeset roman.dev:1
CREATE TABLE product_registry (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    client_id BIGINT NOT NULL,
    account_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    interest_rate DECIMAL(5,2),
    open_date TIMESTAMP
    month_count BIGINT
);

CREATE TABLE payment_registry (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    product_registry_id BIGINT NOT NULL,
    payment_date TIMESTAMP,
    amount DECIMAL(15,2),
    interest_rate_amount DECIMAL(15,2),
    debt_amount DECIMAL(15,2),
    expired BOOLEAN,
    payment_expiration_date TIMESTAMP,
    month_count BIGINT,
    CONSTRAINT fk_payment_registry_product_registry
        FOREIGN KEY (product_registry_id)
        REFERENCES product_registry(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE TABLE error_logs (
    id BIGSERIAL PRIMARY KEY,
    time_stamp TIMESTAMP,
    service_name VARCHAR(255),
    log_type VARCHAR(255),
    method_signature VARCHAR(255),
    exceptions_message TEXT,
    stack_trace TEXT,
    input_params TEXT
);