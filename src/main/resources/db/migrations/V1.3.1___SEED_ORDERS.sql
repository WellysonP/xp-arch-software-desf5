-- 30 orders: 10 por cliente (client_id 1, 2, 3)
INSERT INTO desf5.orders (client_id, status, total_amount) VALUES
-- Client 1 (orders 1-10)
(1, 'PENDING',   39.97),
(1, 'CONFIRMED', 49.99),
(1, 'CANCELLED', 299.99),
(1, 'PENDING',   57.96),
(1, 'CONFIRMED', 179.98),
(1, 'PENDING',   1099.98),
(1, 'CONFIRMED', 44.95),
(1, 'CANCELLED', 899.99),
(1, 'PENDING',   209.98),
(1, 'CONFIRMED', 449.98),
-- Client 2 (orders 11-20)
(2, 'PENDING',   27.97),
(2, 'CONFIRMED', 2499.99),
(2, 'PENDING',   119.98),
(2, 'CANCELLED', 499.99),
(2, 'PENDING',   67.96),
(2, 'CONFIRMED', 899.99),
(2, 'PENDING',   219.98),
(2, 'CANCELLED', 1899.99),
(2, 'CONFIRMED', 499.98),
(2, 'PENDING',   1399.98),
-- Client 3 (orders 21-30)
(3, 'PENDING',   38.97),
(3, 'CONFIRMED', 289.97),
(3, 'PENDING',   799.99),
(3, 'CANCELLED', 39.97),
(3, 'CONFIRMED', 1149.98),
(3, 'PENDING',   299.99),
(3, 'CONFIRMED', 179.97),
(3, 'PENDING',   2399.98),
(3, 'CANCELLED', 199.99),
(3, 'CONFIRMED', 86.93);

-- Items dos pedidos
INSERT INTO desf5.order_items (order_id, product_id, quantity, unit_price) VALUES
-- Order 1: prod 1 (x2) + prod 2 (x1)
(1, 1, 2, 9.99),
(1, 2, 1, 19.99),
-- Order 2: prod 6 (x1)
(2, 6, 1, 49.99),
-- Order 3: prod 17 (x1)
(3, 17, 1, 299.99),
-- Order 4: prod 3 (x3) + prod 4 (x1)
(4, 3, 3, 14.99),
(4, 4, 1, 12.99),
-- Order 5: prod 8 (x2)
(5, 8, 2, 89.99),
-- Order 6: prod 13 (x1) + prod 15 (x1)
(6, 13, 1, 299.99),
(6, 15, 1, 799.99),
-- Order 7: prod 5 (x5)
(7, 5, 5, 8.99),
-- Order 8: prod 19 (x1)
(8, 19, 1, 899.99),
-- Order 9: prod 7 (x1) + prod 10 (x1)
(9, 7, 1, 129.99),
(9, 10, 1, 79.99),
-- Order 10: prod 20 (x1) + prod 16 (x1)
(10, 20, 1, 249.99),
(10, 16, 1, 199.99),
-- Order 11: prod 1 (x1) + prod 5 (x2)
(11, 1, 1, 9.99),
(11, 5, 2, 8.99),
-- Order 12: prod 12 (x1)
(12, 12, 1, 2499.99),
-- Order 13: prod 9 (x1) + prod 6 (x1)
(13, 9, 1, 69.99),
(13, 6, 1, 49.99),
-- Order 14: prod 14 (x1)
(14, 14, 1, 499.99),
-- Order 15: prod 2 (x2) + prod 3 (x1) + prod 4 (x1)
(15, 2, 2, 19.99),
(15, 3, 1, 14.99),
(15, 4, 1, 12.99),
-- Order 16: prod 19 (x1)
(16, 19, 1, 899.99),
-- Order 17: prod 8 (x1) + prod 7 (x1)
(17, 8, 1, 89.99),
(17, 7, 1, 129.99),
-- Order 18: prod 11 (x1)
(18, 11, 1, 1899.99),
-- Order 19: prod 20 (x2)
(19, 20, 2, 249.99),
-- Order 20: prod 17 (x1) + prod 18 (x1)
(20, 17, 1, 299.99),
(20, 18, 1, 1099.99),
-- Order 21: prod 4 (x3)
(21, 4, 3, 12.99),
-- Order 22: prod 7 (x1) + prod 8 (x1) + prod 9 (x1)
(22, 7, 1, 129.99),
(22, 8, 1, 89.99),
(22, 9, 1, 69.99),
-- Order 23: prod 15 (x1)
(23, 15, 1, 799.99),
-- Order 24: prod 2 (x1) + prod 1 (x2)
(24, 2, 1, 19.99),
(24, 1, 2, 9.99),
-- Order 25: prod 19 (x1) + prod 20 (x1)
(25, 19, 1, 899.99),
(25, 20, 1, 249.99),
-- Order 26: prod 13 (x1)
(26, 13, 1, 299.99),
-- Order 27: prod 6 (x2) + prod 10 (x1)
(27, 6, 2, 49.99),
(27, 10, 1, 79.99),
-- Order 28: prod 14 (x1) + prod 11 (x1)
(28, 14, 1, 499.99),
(28, 11, 1, 1899.99),
-- Order 29: prod 16 (x1)
(29, 16, 1, 199.99),
-- Order 30: prod 3 (x4) + prod 5 (x3)
(30, 3, 4, 14.99),
(30, 5, 3, 8.99);
