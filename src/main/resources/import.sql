-- ------------------------------
-- Customers
-- ------------------------------
INSERT INTO customers (id, name, email) VALUES (1, 'Ali Reza', 'ali.reza@example.com');
INSERT INTO customers (id, name, email) VALUES (2, 'Sara Ahmadi', 'sara.ahmadi@example.com');
INSERT INTO customers (id, name, email) VALUES (3, 'Reza Karimi', 'reza.karimi@example.com');

-- ------------------------------
-- Products
-- ------------------------------
INSERT INTO products (id, name, price, description) VALUES (1, 'Laptop', 1500.0, 'High-end gaming laptop');
INSERT INTO products (id, name, price, description) VALUES (2, 'Smartphone', 800.0, 'Latest Android smartphone');
INSERT INTO products (id, name, price, description) VALUES (3, 'Headphones', 120.0, 'Noise-cancelling headphones');
INSERT INTO products (id, name, price, description) VALUES (4, 'Monitor', 300.0, '27-inch 4K monitor');

-- ------------------------------
-- Orders
-- ------------------------------
INSERT INTO orders (id, customer_id, order_date, status) VALUES (1, 1, '2025-10-28T10:30:00', 'NEW');
INSERT INTO orders (id, customer_id, order_date, status) VALUES (2, 2, '2025-10-28T11:00:00', 'NEW');

-- ------------------------------
-- Order Items
-- ------------------------------
INSERT INTO order_items (id, order_id, product_id, quantity, unit_price) VALUES (1, 1, 1, 1, 1500.0);
INSERT INTO order_items (id, order_id, product_id, quantity, unit_price) VALUES (2, 1, 3, 2, 120.0);
INSERT INTO order_items (id, order_id, product_id, quantity, unit_price) VALUES (3, 2, 2, 1, 800.0);
INSERT INTO order_items (id, order_id, product_id, quantity, unit_price) VALUES (4, 2, 4, 1, 300.0);
