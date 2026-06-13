-- Customers
INSERT INTO customers (id, name, tier) VALUES (1, 'Ali Yılmaz',    1);
INSERT INTO customers (id, name, tier) VALUES (2, 'Ayşe Kaya',     2);
INSERT INTO customers (id, name, tier) VALUES (3, 'Mehmet Demir',  2);
INSERT INTO customers (id, name, tier) VALUES (4, 'Fatma Çelik',   3);
INSERT INTO customers (id, name, tier) VALUES (5, 'Hasan Şahin',   1);

-- Products
INSERT INTO products (id, name, category, price) VALUES (1,  'Clean Code',              'Books',       45.00);
INSERT INTO products (id, name, category, price) VALUES (2,  'Effective Java',          'Books',      120.00);
INSERT INTO products (id, name, category, price) VALUES (3,  'Design Patterns',         'Books',      110.00);
INSERT INTO products (id, name, category, price) VALUES (4,  'The Pragmatic Programmer','Books',       95.00);
INSERT INTO products (id, name, category, price) VALUES (5,  'Baby Stroller',           'Baby',       250.00);
INSERT INTO products (id, name, category, price) VALUES (6,  'Baby Monitor',            'Baby',       180.00);
INSERT INTO products (id, name, category, price) VALUES (7,  'Baby Bottle Set',         'Baby',        35.00);
INSERT INTO products (id, name, category, price) VALUES (8,  'LEGO City Set',           'Toys',        80.00);
INSERT INTO products (id, name, category, price) VALUES (9,  'Barbie Doll',             'Toys',        30.00);
INSERT INTO products (id, name, category, price) VALUES (10, 'Remote Control Car',      'Toys',        60.00);
INSERT INTO products (id, name, category, price) VALUES (11, 'Running Shoes',           'Sports',     150.00);
INSERT INTO products (id, name, category, price) VALUES (12, 'Yoga Mat',                'Sports',      40.00);
INSERT INTO products (id, name, category, price) VALUES (13, 'Dumbbell Set',            'Sports',     200.00);
INSERT INTO products (id, name, category, price) VALUES (14, 'Laptop Stand',            'Electronics', 55.00);
INSERT INTO products (id, name, category, price) VALUES (15, 'Wireless Mouse',          'Electronics', 75.00);

-- Orders
INSERT INTO orders (id, status, order_date, customer_id) VALUES (1,  'delivered', '2021-02-03', 1);
INSERT INTO orders (id, status, order_date, customer_id) VALUES (2,  'delivered', '2021-02-10', 2);
INSERT INTO orders (id, status, order_date, customer_id) VALUES (3,  'delivered', '2021-02-14', 3);
INSERT INTO orders (id, status, order_date, customer_id) VALUES (4,  'pending',   '2021-02-20', 2);
INSERT INTO orders (id, status, order_date, customer_id) VALUES (5,  'delivered', '2021-03-01', 4);
INSERT INTO orders (id, status, order_date, customer_id) VALUES (6,  'delivered', '2021-03-14', 1);
INSERT INTO orders (id, status, order_date, customer_id) VALUES (7,  'pending',   '2021-03-14', 5);
INSERT INTO orders (id, status, order_date, customer_id) VALUES (8,  'delivered', '2021-03-15', 2);
INSERT INTO orders (id, status, order_date, customer_id) VALUES (9,  'pending',   '2021-03-15', 3);
INSERT INTO orders (id, status, order_date, customer_id) VALUES (10, 'delivered', '2021-03-20', 4);
INSERT INTO orders (id, status, order_date, customer_id) VALUES (11, 'delivered', '2021-03-25', 1);
INSERT INTO orders (id, status, order_date, customer_id) VALUES (12, 'delivered', '2021-03-28', 2);
INSERT INTO orders (id, status, order_date, customer_id) VALUES (13, 'pending',   '2021-04-05', 3);

-- Order-Product relationships
INSERT INTO order_products (order_id, product_id) VALUES (1, 1);
INSERT INTO order_products (order_id, product_id) VALUES (1, 2);
INSERT INTO order_products (order_id, product_id) VALUES (2, 5);
INSERT INTO order_products (order_id, product_id) VALUES (2, 7);
INSERT INTO order_products (order_id, product_id) VALUES (3, 6);
INSERT INTO order_products (order_id, product_id) VALUES (3, 8);
INSERT INTO order_products (order_id, product_id) VALUES (4, 3);
INSERT INTO order_products (order_id, product_id) VALUES (4, 9);
INSERT INTO order_products (order_id, product_id) VALUES (4, 10);
INSERT INTO order_products (order_id, product_id) VALUES (5, 11);
INSERT INTO order_products (order_id, product_id) VALUES (5, 12);
INSERT INTO order_products (order_id, product_id) VALUES (6, 2);
INSERT INTO order_products (order_id, product_id) VALUES (6, 14);
INSERT INTO order_products (order_id, product_id) VALUES (7, 15);
INSERT INTO order_products (order_id, product_id) VALUES (7, 8);
INSERT INTO order_products (order_id, product_id) VALUES (8, 5);
INSERT INTO order_products (order_id, product_id) VALUES (8, 6);
INSERT INTO order_products (order_id, product_id) VALUES (9, 1);
INSERT INTO order_products (order_id, product_id) VALUES (9, 4);
INSERT INTO order_products (order_id, product_id) VALUES (10, 13);
INSERT INTO order_products (order_id, product_id) VALUES (10, 15);
INSERT INTO order_products (order_id, product_id) VALUES (11, 9);
INSERT INTO order_products (order_id, product_id) VALUES (11, 10);
INSERT INTO order_products (order_id, product_id) VALUES (12, 3);
INSERT INTO order_products (order_id, product_id) VALUES (12, 4);
INSERT INTO order_products (order_id, product_id) VALUES (13, 2);
INSERT INTO order_products (order_id, product_id) VALUES (13, 11);
