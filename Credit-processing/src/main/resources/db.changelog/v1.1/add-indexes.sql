-- liquibase formatted sql

-- changeset roman.dev:2
CREATE INDEX idx_product_registry_client_id ON product_registry(client_id);
CREATE INDEX idx_product_registry_account_id ON product_registry(account_id);
CREATE INDEX idx_product_registry_product_id ON product_registry(product_id);

CREATE INDEX idx_payment_registry_product_id ON payment_registry(product_registry_id);
CREATE INDEX idx_payment_registry_payment_date ON payment_registry(payment_date);
CREATE INDEX idx_payment_registry_expired ON payment_registry(expired);