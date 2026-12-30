CREATE DATABASE IF NOT EXISTS bookstore DEFAULT CHARSET utf8mb4;
USE bookstore;

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    nickname VARCHAR(50),
    avatar VARCHAR(255),
    role VARCHAR(20) DEFAULT 'USER'
);

-- 2. 图书表 (根据题目参考字段)
CREATE TABLE books (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    seller_id INT,
    stock INT DEFAULT 0,
    author VARCHAR(255),
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    like_count INT DEFAULT 0,
    comment_count INT DEFAULT 0,
    category VARCHAR(255),
    status INT DEFAULT 1, -- 1上架 0下架
    FOREIGN KEY (seller_id) REFERENCES users(id)
);

-- 3. 订单表
CREATE TABLE orders (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    book_id INT,
    quantity INT,
    total_price DECIMAL(10,2),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (book_id) REFERENCES books(id)
);

-- 4. 收藏表
CREATE TABLE favorites (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    book_id INT,
    UNIQUE KEY unique_fav (user_id, book_id)
);

-- 插入初始管理员和测试图书

INSERT INTO books (title, description, price, seller_id, stock, author, category) VALUES
('Java编程思想', 'Java经典著作', 89.00, 1, 100, 'Bruce Eckel', '科技'),
('三体', '刘慈欣科幻巨作', 45.00, 1, 50, '刘慈欣', '文学'),
('深入理解计算机系统', 'CSAPP神书', 120.00, 1, 30, 'Randal', '科技');

select * from users;

select * from users;

select * from users;

USE bookstore;
ALTER TABLE orders ADD COLUMN status VARCHAR(20) DEFAULT '待发货';