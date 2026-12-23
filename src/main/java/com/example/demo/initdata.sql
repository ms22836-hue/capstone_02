CREATE DATABASE IF NOT EXISTS capstone_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE capstone_db;

CREATE TABLE IF NOT EXISTS users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  role VARCHAR(20) NOT NULL,
  first_name VARCHAR(50) NOT NULL,
  last_name VARCHAR(50) NOT NULL,
  password VARCHAR(255) NOT NULL,
  phone_num INT,
  address VARCHAR(255),
  status VARCHAR(20) DEFAULT 'Active'
);

CREATE TABLE IF NOT EXISTS violations (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT NOT NULL,
  description VARCHAR(255) NOT NULL,
  status VARCHAR(20) DEFAULT 'Open',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_violations_user FOREIGN KEY (user_id) REFERENCES users(id)
);

INSERT IGNORE INTO users (username, role, first_name, last_name, password, phone_num, address, status) VALUES
  ('owner5825', 'Manager', 'David', 'Kim', '0000', '12345678', '123 st', 'Active'),
  ('test1', 'Employee', 'David', 'Beckham', '1111', '1033334444', '456 st', 'Active'),
  ('test2', 'Employee', 'Lionel', 'Messi', '2222', '1044433333', '789 st', 'Active');

