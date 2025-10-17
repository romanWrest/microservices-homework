-- liquibase formatted sql

-- changeset roman.dev:1
CREATE TABLE accounts (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    client_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    balance DECIMAL(19,4),
    interest_rate DECIMAL(5,4),
    is_recalc BOOLEAN,
    card_exist BOOLEAN,
    status VARCHAR(50)
);

CREATE TABLE cards (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    account_id BIGINT NOT NULL,
    card_id VARCHAR(255) NOT NULL,
    payment_system VARCHAR(100),
    status VARCHAR(50)
);

CREATE TABLE payments (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    account_id BIGINT NOT NULL,
    payment_date TIMESTAMP,
    amount DECIMAL(19,4),
    is_credit BOOLEAN,
    payed_at TIMESTAMP,
    expired BOOLEAN,
    type VARCHAR(50)
);

CREATE TABLE transactions (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    account_id BIGINT NOT NULL,
    card_id BIGINT,
    type VARCHAR(100),
    amount DECIMAL(19,4),
    status VARCHAR(50),
    timestamp TIMESTAMP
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