-- liquibase formatted sql

-- changeset roman.dev:3
INSERT INTO users (login, password, email) VALUES
('ivanov', '12345678', 'ivanov@example.com'),
('petrov', '12345678', 'petrov@example.com');

INSERT INTO products (name, key, create_date, product_id) VALUES
('Дебетовая карта', 'DEBIT_CARD', CURRENT_TIMESTAMP, 'CARD-001'),
('Кредитная карта', 'CREDIT_CARD', CURRENT_TIMESTAMP, 'CARD-002'),
('Вклад "Накопительный"', 'DEPOSIT', CURRENT_TIMESTAMP, 'DEP-001'),
('Ипотека', 'MORTGAGE', CURRENT_TIMESTAMP, 'MORT-001');

INSERT INTO clients (client_id, user_id, first_name, middle_name, last_name, date_of_birth, document_type, document_id, document_prefix, document_suffix) VALUES
('951100000001', 1, 'Иван', 'Иванович', 'Иванов', '1990-05-15', 'PASSPORT', '1234567890', '45', '123'),
('051200000002', 2, 'Петр', 'Александрович', 'Петров', '1985-12-20', 'PASSPORT', '0987654321', '77', '456');

INSERT INTO client_products (client_id, product_id, open_date, close_date, status)
VALUES
(1, 1, '2023-10-01 09:30:00', NULL, 'ACTIVE'),
(1, 2, '2022-05-15 14:22:00', '2023-11-20 11:05:00', 'CLOSED'),
(2, 3, '2024-01-20 16:45:00', NULL, 'ACTIVE'),
(2, 4, '2023-06-10 12:00:00', NULL, 'ACTIVE');