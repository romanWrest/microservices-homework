-- liquibase formatted sql

-- changeset roman.dev:3
INSERT INTO accounts (client_id, product_id, balance, interest_rate, is_recalc, card_exist, status) VALUES
(1, 101, 10000.0000, 0.0500, true, true, 'ACTIVE'),
(1, 102, 2500.5000, 0.0300, false, false, 'ACTIVE'),
(2, 101, 75000.2500, 0.0450, true, true, 'ACTIVE'),
(3, 103, 1500.0000, 0.0250, false, true, 'BLOCKED'),
(4, 102, 50000.7500, 0.0425, true, false, 'ACTIVE'),
(5, 101, 12000.0000, 0.0375, false, true, 'CLOSED'),
(2, 104, 30000.0000, 0.0480, true, true, 'ACTIVE'),
(6, 103, 8000.2500, 0.0320, false, false, 'ACTIVE'),
(7, 101, 45000.5000, 0.0400, true, true, 'SUSPENDED'),
(8, 102, 2000.0000, 0.0280, false, true, 'ACTIVE');

INSERT INTO cards (account_id, card_id, payment_system, status) VALUES
(1, 'CARD_001', 'VISA', 'ACTIVE'),
(1, 'CARD_002', 'MASTERCARD', 'ACTIVE'),
(3, 'CARD_003', 'VISA', 'BLOCKED'),
(5, 'CARD_004', 'MIR', 'ACTIVE'),
(7, 'CARD_005', 'VISA', 'SUSPENDED'),
(8, 'CARD_006', 'MASTERCARD', 'ACTIVE'),
(2, 'CARD_007', 'VISA', 'ACTIVE'),
(2, 'CARD_008', 'MIR', 'CLOSED'),
(4, 'CARD_009', 'VISA', 'ACTIVE'),
(6, 'CARD_010', 'MASTERCARD', 'ACTIVE');

INSERT INTO payments (account_id, payment_date, amount, is_credit, payed_at, expired, type) VALUES
(1, '2024-01-15 10:00:00', 1000.0000, false, '2024-01-15 10:05:00', false, 'TRANSFER'),
(1, '2024-01-16 14:30:00', 500.5000, true, '2024-01-16 14:35:00', false, 'DEPOSIT'),
(2, '2024-01-17 09:15:00', 2500.7500, false, '2024-01-17 09:20:00', false, 'WITHDRAWAL'),
(3, '2024-01-18 16:45:00', 100.0000, true, '2024-01-18 16:50:00', true, 'TRANSFER'),
(4, '2024-01-19 11:30:00', 3000.2500, false, '2024-01-19 11:35:00', true, 'DEPOSIT'),
(5, '2024-01-20 13:20:00', 750.5000, true, '2024-01-20 13:25:00', true, 'WITHDRAWAL'),
(6, '2024-01-21 15:10:00', 2000.0000, false, '2024-01-21 15:15:00', false, 'TRANSFER'),
(7, '2024-01-22 08:45:00', 150.7500, true, '2024-01-22 08:50:00', false, 'DEPOSIT'),
(8, '2024-01-23 12:30:00', 4000.5000, false, '2024-01-23 12:35:00', true, 'WITHDRAWAL'),
(1, '2024-01-24 17:00:00', 1200.2500, true, '2024-01-24 17:05:00', false, 'TRANSFER');

INSERT INTO transactions (account_id, card_id, type, amount, status, timestamp) VALUES
(1, 1, 'PURCHASE', 150.5000, 'COMPLETED', '2024-01-15 10:30:00'),
(1, 2, 'WITHDRAWAL', 200.0000, 'COMPLETED', '2024-01-16 11:45:00'),
(2, 7, 'TRANSFER', 1000.7500, 'PENDING', '2024-01-17 12:15:00'),
(3, 3, 'PURCHASE', 50.2500, 'FAILED', '2024-01-18 13:30:00'),
(4, 9, 'DEPOSIT', 500.0000, 'COMPLETED', '2024-01-19 14:45:00'),
(5, 4, 'WITHDRAWAL', 300.7500, 'COMPLETED', '2024-01-20 15:20:00'),
(6, 10, 'TRANSFER', 750.5000, 'PENDING', '2024-01-21 16:35:00'),
(7, 5, 'PURCHASE', 120.2500, 'FAILED', '2024-01-22 17:50:00'),
(8, 6, 'DEPOSIT', 1000.0000, 'COMPLETED', '2024-01-23 18:15:00'),
(2, 8, 'WITHDRAWAL', 450.7500, 'COMPLETED', '2024-01-24 19:30:00');