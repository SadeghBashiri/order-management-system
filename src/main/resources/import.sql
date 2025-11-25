-- ==========================
-- Categories
-- ==========================
INSERT INTO categories (id, name, parent_id, created_at, updated_at) VALUES (1, 'Electronics', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO categories (id, name, parent_id, created_at, updated_at) VALUES (2, 'Mobile Phones', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO categories (id, name, parent_id, created_at, updated_at) VALUES (3, 'Laptops', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ==========================
-- Customers
-- ==========================
INSERT INTO customers (id, name, email, created_at, updated_at) VALUES (1, 'Alice', 'alice@example.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO customers (id, name, email, created_at, updated_at) VALUES (2, 'Bob', 'bob@example.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ==========================
-- Products
-- ==========================
INSERT INTO products (id, name, price, expiration_date, description, category_id, created_at, updated_at) VALUES (1, 'iPhone 15', 1200, '2026-12-31', 'Latest iPhone model', 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO products (id, name, price, expiration_date, description, category_id, created_at, updated_at) VALUES (2, 'MacBook Pro', 2500, '2027-12-31', 'Powerful laptop', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ==========================
-- Product Images
-- ==========================
INSERT INTO product_images (product_id, image_url) VALUES (1, 'https://example.com/images/iphone15-1.jpg');
INSERT INTO product_images (product_id, image_url) VALUES (1, 'https://example.com/images/iphone15-2.jpg');
INSERT INTO product_images (product_id, image_url) VALUES (2, 'https://example.com/images/macbookpro.jpg');

-- ==========================
-- Orders
-- ==========================
INSERT INTO orders (id, customer_id, order_date, status, total_amount, tax, shipping_cost, created_at, updated_at) VALUES (1, 1, CURRENT_TIMESTAMP, 'NEW', 1200, 100, 20, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ==========================
-- Order Items
-- ==========================
INSERT INTO order_items (id, order_id, product_id, quantity, unit_price, created_at, updated_at) VALUES (1, 1, 1, 1, 1200, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ==========================
-- Campaigns
-- ==========================
INSERT INTO campaigns (id, name, category_id, discount_amount, discount_type, start_date, end_date, created_at, updated_at) VALUES (1, 'Black Friday', 2, 100, 'FIXED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP + INTERVAL '7' DAY, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ==========================
-- Inventory Transactions
-- ==========================
INSERT INTO inventory_transactions (id, product_id, quantity, type, order_id, transaction_date, created_at, updated_at) VALUES (1, 1, 10, 'IN', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO inventory_transactions (id, product_id, quantity, type, order_id, transaction_date, created_at, updated_at) VALUES (2, 1, 1, 'OUT', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
