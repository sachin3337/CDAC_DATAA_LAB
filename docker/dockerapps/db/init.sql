CREATE DATABASE store;
USE store;
CREATE TABLE products(id INT PRIMARY KEY AUTO_INCREMENT, name VARCHAR(40));

INSERT INTO products (name, price) VALUES 
('Wireless Mouse', 25.99),
('Mechanical Keyboard', 79.50),
('USB-C Hub', 34.00),
('27-inch Monitor', 249.99),
('Laptop Stand', 29.95);