--liquibase formatted sql

--changeset roman.dev:2 runOnChange:false
CREATE INDEX idx_clients_user_id ON clients(user_id);
CREATE INDEX idx_clients_client_id ON clients(client_id);
CREATE INDEX idx_products_product_id ON products(product_id);
CREATE INDEX idx_client_products_client_id ON client_products(client_id);
CREATE INDEX idx_client_products_product_id ON client_products(product_id);