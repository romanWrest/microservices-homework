-- liquibase formatted sql

-- changeset roman.dev:3
INSERT INTO product_registry (client_id, account_id, product_id, interest_rate, open_date, month_count) VALUES
(1, 1001, 5001, 5.50, '2024-01-15 10:30:00', 5),
(2, 1002, 5002, 7.25, '2024-02-20 14:45:00', 6);

INSERT INTO payment_registry (product_registry_id, payment_date, amount, interest_rate_amount, debt_amount, expired, payment_expiration_date) VALUES
(1, '2024-03-15 12:00:00', 15000.00, 825.00, 14175.00, false, '2024-03-20 23:59:59'),
(2, '2024-04-20 09:30:00', 25000.00, 1812.50, 23187.50, false, '2024-04-25 23:59:59');