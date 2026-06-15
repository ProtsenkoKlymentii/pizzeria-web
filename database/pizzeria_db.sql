CREATE DATABASE IF NOT EXISTS pizzeria_db;
USE pizzeria_db;

-- 1. Створюємо допоміжну сутність Клієнтів
CREATE TABLE IF NOT EXISTS customer (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

-- 2. Створюємо основну сутність Замовлень
-- Поле pizza_ids додано відразу у визначення таблиці для чистого створення
CREATE TABLE IF NOT EXISTS orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    address VARCHAR(255) NOT NULL,
    customer_id INT,
    pizza_ids VARCHAR(255) NOT NULL DEFAULT '1',
    FOREIGN KEY (customer_id) REFERENCES customer(id) ON DELETE CASCADE
);

-- 3. Додаємо тестових клієнтів (щоб було кого вибирати у випадаючому списку)
INSERT INTO customer (name) VALUES ('Климентій');
INSERT INTO customer (name) VALUES ('Євгенія');