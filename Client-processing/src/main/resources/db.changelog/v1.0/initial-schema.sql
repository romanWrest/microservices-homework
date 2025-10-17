--liquibase formatted sql

--changeset roman.dev:1 runOnChange:false
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    login VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    key VARCHAR(50) NOT NULL,
    create_date TIMESTAMP NOT NULL,
    product_id VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE clients (
    id BIGSERIAL PRIMARY KEY,
    client_id VARCHAR(12) NOT NULL UNIQUE,
    user_id BIGINT NOT NULL,
    first_name VARCHAR(255) NOT NULL,
    middle_name VARCHAR(255),
    last_name VARCHAR(255) NOT NULL,
    date_of_birth DATE NOT NULL,
    document_type VARCHAR(50) NOT NULL,
    document_id VARCHAR(255),
    document_prefix VARCHAR(255),
    document_suffix VARCHAR(255),
    CONSTRAINT fk_client_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE client_products (
    id BIGSERIAL PRIMARY KEY,
    client_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    open_date TIMESTAMP NOT NULL,
    close_date TIMESTAMP,
    status VARCHAR(50) NOT NULL,
    CONSTRAINT fk_client_product_client FOREIGN KEY (client_id) REFERENCES clients(id),
    CONSTRAINT fk_client_product_product FOREIGN KEY (product_id) REFERENCES products(id)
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

--changeset roman.dev:2 runOnChange:false
ALTER TABLE clients
    ADD COLUMN role VARCHAR(50) NOT NULL DEFAULT 'CURRENT_CLIENT',
    ADD COLUMN password VARCHAR(255) NOT NULL DEFAULT 'default_password';

ALTER TABLE users
    ADD COLUMN role VARCHAR(50) NOT NULL DEFAULT 'CURRENT_CLIENT';