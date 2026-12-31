USE ecommerce_db;

INSERT INTO Users (name, email, password, phone) VALUES
('Aarav Sharma', 'aarav@gmail.com', 'pass123', '9876500001'),
('Isha Patel', 'isha@gmail.com', 'pass123', '9876500002'),
('Rohan Desai', 'rohan@gmail.com', 'pass123', '9876500003'),
('Sneha Kulkarni', 'sneha@gmail.com', 'pass123', '9876500004'),
('Kabir Shah', 'kabir@gmail.com', 'pass123', '9876500005'),
('Ananya Joshi', 'ananya@gmail.com', 'pass123', '9876500006'),
('Vivaan Mehta', 'vivaan@gmail.com', 'pass123', '9876500007'),
('Diya Nair', 'diya@gmail.com', 'pass123', '9876500008'),
('Aditya Rao', 'aditya@gmail.com', 'pass123', '9876500009'),
('Mira Singh', 'mira@gmail.com', 'pass123', '9876500010');

INSERT INTO Products (product_name, price, stock) VALUES
('Laptop', 55000, 12),
('Smartphone', 22000, 25),
('Headphones', 2500, 40),
('Keyboard', 1200, 30),
('Mouse', 700, 50),
('Monitor', 12000, 15),
('USB Drive', 600, 60),
('Webcam', 3200, 18),
('Printer', 8500, 10),
('Tablet', 18000, 20);

INSERT INTO Orders (user_id, order_date, total_amount, status) VALUES
(1, '2026-01-02', 55000, 'Delivered'),
(2, '2026-01-03', 22000, 'Delivered'),
(3, '2026-01-04', 2500, 'Shipped'),
(4, '2026-01-05', 1200, 'Pending'),
(5, '2026-01-06', 700, 'Delivered'),
(1, '2026-01-07', 12000, 'Shipped'),
(6, '2026-01-08', 600, 'Delivered'),
(7, '2026-01-09', 3200, 'Pending'),
(8, '2026-01-10', 8500, 'Delivered'),
(9, '2026-01-11', 18000, 'Cancelled'),
(2, '2026-01-12', 2500, 'Delivered'),
(3, '2026-01-13', 55000, 'Shipped'),
(4, '2026-01-14', 1200, 'Delivered'),
(5, '2026-01-15', 22000, 'Pending'),
(10, '2026-01-16', 8500, 'Cancelled');

UPDATE Users
SET phone = '9876511111'
WHERE user_id = 1;

UPDATE Products
SET stock = 20
WHERE product_id = 1;

DELETE FROM Orders
WHERE order_id = 15 AND status = 'Cancelled';

SELECT * FROM Users;

SELECT * FROM Products
WHERE price > 5000
ORDER BY price DESC;

SELECT * FROM Orders
WHERE status = 'Delivered'
ORDER BY order_date DESC;

SELECT COUNT(*) AS total_orders
FROM Orders;

SELECT SUM(total_amount) AS delivered_sales
FROM Orders
WHERE status = 'Delivered';

SELECT ROUND(AVG(total_amount), 2) AS average_order_value
FROM Orders;

SELECT order_id, user_id, total_amount
FROM Orders
ORDER BY total_amount DESC
LIMIT 1;

SELECT status, COUNT(*) AS number_of_orders
FROM Orders
GROUP BY status
ORDER BY number_of_orders DESC;

SELECT status, SUM(total_amount) AS sales_total
FROM Orders
GROUP BY status
ORDER BY sales_total DESC;

SELECT u.user_id, u.name, COUNT(o.order_id) AS order_count
FROM Users u
JOIN Orders o ON u.user_id = o.user_id
GROUP BY u.user_id, u.name
HAVING COUNT(o.order_id) > 1;

SELECT u.user_id, u.name, SUM(o.total_amount) AS total_spent
FROM Users u
JOIN Orders o ON u.user_id = o.user_id
GROUP BY u.user_id, u.name
HAVING SUM(o.total_amount) > 20000
ORDER BY total_spent DESC;

SELECT YEAR(order_date) AS sales_year,
MONTH(order_date) AS sales_month,
SUM(total_amount) AS monthly_sales
FROM Orders
GROUP BY YEAR(order_date), MONTH(order_date);

SELECT product_id, product_name, stock
FROM Products
WHERE stock < 20
ORDER BY stock ASC;

SELECT o.order_id, u.name, o.order_date,
o.total_amount, o.status
FROM Orders o
JOIN Users u ON o.user_id = u.user_id
ORDER BY o.order_date;