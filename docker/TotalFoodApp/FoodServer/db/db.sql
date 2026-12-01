DROP DATABASE IF EXISTS foodordering_db;
CREATE DATABASE foodordering_db;
USE foodordering_db;

CREATE TABLE user(
    uid INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(20),
    email VARCHAR(50),
    password VARCHAR(100),
    mobile CHAR(10)
);

CREATE TABLE food(
    fid INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(20),
    price DECIMAL(7,2),
    description VARCHAR(300),
    image VARCHAR(100)
);

CREATE TABLE orders (
    oid INT PRIMARY KEY AUTO_INCREMENT,
    uid INT,
    odate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    deldate TIMESTAMP,
    total_amount DECIMAL(9,2),
    FOREIGN KEY (uid) REFERENCES user(uid) ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE orderdetails(
    oid INT,
    fid INT,
    quantity INT,
    FOREIGN KEY (oid) REFERENCES orders(oid) ON DELETE CASCADE ON UPDATE CASCADE
);

-- =================================
-- USER DATA
-- =================================

INSERT INTO user (name, email, password, mobile) VALUES
('Sachin', 'sachin@gmail.com', 'sachin123', '9876543210'),
('Rahul', 'rahul@gmail.com', 'rahul123', '9876543211'),
('Amit', 'amit@gmail.com', 'amit123', '9876543212'),
('Priya', 'priya@gmail.com', 'priya123', '9876543213'),
('Sneha', 'sneha@gmail.com', 'sneha123', '9876543214');

-- =================================
-- FOOD DATA
-- =================================

INSERT INTO food (name, price, description, image) VALUES
('Pizza', 199.00, 'Delicious cheese pizza', 'pizza.jpg'),
('Burger', 99.00, 'Fresh vegetable burger', 'burger.jpg'),
('Pasta', 149.00, 'Creamy white sauce pasta', 'pasta.jpg'),
('Sandwich', 79.00, 'Grilled cheese samosa', 'samosa.jpg'),
('French Fries', 89.00, 'Crispy golden french fries', 'fries.jpg'),
('Biryani', 199.00, 'Delicious spicy veg biryani', 'vegbiryani.jpg'),
('Dosa', 69.00, 'South Indian masala dosa', 'dosa.jpg'),
('Cold Coffee', 99.00, 'Chilled cake', 'cake.jpg'),
('Paneer Roll', 129.00, 'Spicy paneer roll', 'roll.jpg'),
('Ice Cream', 59.00, 'Vanilla ice cream and Chaas', 'chaas.jpg');

-- =================================
-- ORDER DATA
-- =================================

INSERT INTO orders (uid, odate, deldate, total_amount) VALUES
(1, '2026-11-28 12:30:00', '2026-11-28 13:00:00', 397.00),
(2, '2026-11-28 13:00:00', '2026-11-28 13:35:00', 297.00),
(3, '2026-11-28 14:00:00', '2026-11-28 14:40:00', 238.00),
(1, '2026-11-29 12:00:00', '2026-11-29 12:30:00', 248.00),
(4, '2026-11-29 15:00:00', '2026-11-29 15:35:00', 258.00),
(5, '2026-11-29 19:00:00', '2026-11-29 19:40:00', 298.00);

-- =================================
-- ORDER DETAILS DATA
-- =================================

INSERT INTO orderdetails (oid, fid, quantity) VALUES
(1, 1, 2),
(2, 2, 3),
(3, 4, 1),
(3, 5, 1),
(3, 7, 1),
(4, 3, 1),
(4, 8, 1),
(5, 6, 1),
(5, 9, 1),
(6, 1, 1),
(6, 10, 1),
(6, 8, 1);