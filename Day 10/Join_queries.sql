USE ecommerce_db;

CREATE TABLE Categories (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(100) NOT NULL UNIQUE
);

ALTER TABLE Products
ADD category_id INT;

ALTER TABLE Products
ADD CONSTRAINT fk_product_category
FOREIGN KEY (category_id)
REFERENCES Categories(category_id);

CREATE TABLE Order_Items (
    order_item_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    FOREIGN KEY (order_id) REFERENCES Orders(order_id),
    FOREIGN KEY (product_id) REFERENCES Products(product_id)
);

INSERT INTO Categories (category_name)
VALUES
('Electronics'),
('Clothing'),
('Books'),
('Accessories');

UPDATE Products
SET category_id = 1
WHERE product_id = 1;

UPDATE Products
SET category_id = 2
WHERE product_id = 2;

UPDATE Products
SET category_id = 3
WHERE product_id = 3;

INSERT INTO Order_Items (order_id, product_id, quantity)
VALUES
(1, 1, 2),
(1, 2, 1),
(2, 3, 2);

SELECT
    u.user_id,
    u.name,
    o.order_id,
    o.order_date,
    o.total_amount
FROM Users u
INNER JOIN Orders o
ON u.user_id = o.user_id;

SELECT
    u.user_id,
    u.name,
    o.order_id,
    o.total_amount
FROM Users u
LEFT JOIN Orders o
ON u.user_id = o.user_id;

SELECT
    u.user_id,
    u.name,
    o.order_id,
    o.order_date,
    o.total_amount
FROM Users u
RIGHT JOIN Orders o
ON u.user_id = o.user_id;

SELECT
    u.user_id,
    u.name,
    o.order_id,
    o.total_amount
FROM Users u
LEFT JOIN Orders o
ON u.user_id = o.user_id

UNION

SELECT
    u.user_id,
    u.name,
    o.order_id,
    o.total_amount
FROM Users u
RIGHT JOIN Orders o
ON u.user_id = o.user_id;

SELECT
    u.name AS customer_name,
    o.order_id,
    o.order_date,
    p.product_name,
    oi.quantity,
    p.price,
    (oi.quantity * p.price) AS item_total
FROM Users u
INNER JOIN Orders o
ON u.user_id = o.user_id
INNER JOIN Order_Items oi
ON o.order_id = oi.order_id
INNER JOIN Products p
ON oi.product_id = p.product_id
ORDER BY u.name;

SELECT
    p.product_id,
    p.product_name,
    p.price
FROM Products p
LEFT JOIN Order_Items oi
ON p.product_id = oi.product_id
WHERE oi.product_id IS NULL;

SELECT
    c.category_name,
    SUM(oi.quantity * p.price) AS total_revenue
FROM Categories c
INNER JOIN Products p
ON c.category_id = p.category_id
INNER JOIN Order_Items oi
ON p.product_id = oi.product_id
GROUP BY c.category_id, c.category_name
ORDER BY total_revenue DESC;

SHOW TABLES;

SELECT * FROM Users;

SELECT * FROM Products;

SELECT * FROM Orders;

SELECT * FROM Categories;

SELECT * FROM Order_Items;