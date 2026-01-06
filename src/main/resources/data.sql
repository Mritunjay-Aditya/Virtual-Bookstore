
-- =========================================================
-- Roles
-- =========================================================
INSERT INTO roles (id, name) VALUES (1, 'ROLE_USER') ON CONFLICT DO NOTHING;
INSERT INTO roles (id, name) VALUES (2, 'ROLE_ADMIN') ON CONFLICT DO NOTHING;

-- =========================================================
-- Admin User (email: aditya@test.com)
-- NOTE: Replace the password hash if you change the plaintext.
-- The hash below corresponds to the plaintext: Admin@123
-- =========================================================
INSERT INTO users (id, email, password, full_name, enabled, created_at)
VALUES (
  100,
  'aditya@test.com',
  '$2a$10$ZrJYc7Qe2bQm2C7w5pHf1O1b1EJQO1W7lK2HfYyC8s3k3cQ0sCwzS', -- BCrypt(Admin@123) EXAMPLE
  'Admin User Aditya',
  true,
  NOW()
)
ON CONFLICT DO NOTHING;

-- Attach admin role
INSERT INTO user_roles (user_id, role_id) VALUES (100, 2) ON CONFLICT DO NOTHING;

-- =========================================================
-- OPTIONAL: Sample Categories & Books (for easy testing)
-- =========================================================
INSERT INTO categories (id, name) VALUES
  (10, 'Technology'),
  (11, 'Fiction'),
  (12, 'Business')
ON CONFLICT DO NOTHING;

INSERT INTO books (id, title, author, isbn, description, price, stock, cover_image_url, avg_rating, created_at) VALUES
  (1000, 'Spring Boot in Action', 'Craig Walls', '9781617292545', 'Practical guide to Spring Boot', 799.00, 25, NULL, 0, NOW()),
  (1001, 'Clean Code', 'Robert C. Martin', '9780132350884', 'A Handbook of Agile Software Craftsmanship', 999.00, 30, NULL, 0, NOW()),
  (1002, 'The Pragmatic Programmer', 'Andrew Hunt, David Thomas', '9780201616224', 'Journey to Mastery', 899.00, 20, NULL, 0, NOW()),
  (1003, 'The Alchemist', 'Paulo Coelho', '9780061122415', 'A fable about following your dream', 399.00, 50, NULL, 0, NOW())
ON CONFLICT DO NOTHING;

-- Book-Category links
INSERT INTO book_categories (book_id, category_id) VALUES
  (1000, 10),
  (1001, 10),
  (1002, 10),
  (1003, 11)
ON CONFLICT DO NOTHING;

-- =========================================================
-- Sequence alignment (avoid ID collisions on future inserts)
-- =========================================================
SELECT setval('roles_id_seq',        (SELECT COALESCE(MAX(id), 1) FROM roles));
SELECT setval('users_id_seq',        (SELECT COALESCE(MAX(id), 1) FROM users));
SELECT setval('categories_id_seq',   (SELECT COALESCE(MAX(id), 1) FROM categories));
SELECT setval('books_id_seq',        (SELECT COALESCE(MAX(id), 1) FROM books));
SELECT setval('carts_id_seq',        (SELECT COALESCE(MAX(id), 1) FROM carts));
SELECT setval('cart_items_id_seq',   (SELECT COALESCE(MAX(id), 1) FROM cart_items));
SELECT setval('orders_id_seq',       (SELECT COALESCE(MAX(id), 1) FROM orders));
SELECT setval('order_items_id_seq',  (SELECT COALESCE(MAX(id), 1) FROM order_items));
