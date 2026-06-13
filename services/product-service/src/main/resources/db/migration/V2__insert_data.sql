-- =========================
-- Insert Categories
-- =========================
INSERT INTO category (id, name, description) VALUES
                                                 (1, 'Electronics', 'Devices and electronic items'),
                                                 (2, 'Books', 'Educational and entertainment books'),
                                                 (3, 'Clothing', 'Men and women apparel'),
                                                 (4, 'Home Appliances', 'Appliances for home use'),
                                                 (5, 'Sports', 'Sports and fitness equipment');


-- =========================
-- Insert Products
-- =========================
INSERT INTO product (id, name, description, available_quantity, price, category_id) VALUES

-- Electronics
(1, 'iPhone 14', 'Apple smartphone', 50, 999.99, 1),
(2, 'Samsung Galaxy S22', 'Android smartphone', 70, 799.99, 1),
(3, 'Dell XPS 13', 'Ultrabook laptop', 25, 1199.99, 1),
(4, 'Sony Headphones', 'Noise cancelling headphones', 40, 199.99, 1),

-- Books
(5, 'Java Programming', 'Beginner to advanced Java', 120, 29.99, 2),
(6, 'Spring Boot in Action', 'Spring Boot deep dive', 90, 39.99, 2),
(7, 'Clean Code', 'Best practices for coding', 60, 34.99, 2),

-- Clothing
(8, 'T-Shirt', 'Cotton casual t-shirt', 200, 9.99, 3),
(9, 'Jeans', 'Blue denim jeans', 150, 24.99, 3),
(10, 'Jacket', 'Winter jacket', 80, 49.99, 3),

-- Home Appliances
(11, 'Microwave Oven', '800W microwave oven', 30, 89.99, 4),
(12, 'Refrigerator', 'Double door fridge', 15, 499.99, 4),
(13, 'Washing Machine', 'Front load washing machine', 20, 399.99, 4),

-- Sports
(14, 'Football', 'Standard size football', 100, 14.99, 5),
(15, 'Cricket Bat', 'Professional cricket bat', 60, 59.99, 5),
(16, 'Dumbbells', '10kg dumbbell set', 50, 49.99, 5),

-- No Category (testing FK nullable + ON DELETE SET NULL)
(17, 'Generic Product', 'Uncategorized item', 40, 19.99, NULL);


-- =========================
-- Sync Sequences (IMPORTANT)
-- =========================
SELECT setval('category_seq', (SELECT MAX(id) FROM category));
SELECT setval('product_seq', (SELECT MAX(id) FROM product));