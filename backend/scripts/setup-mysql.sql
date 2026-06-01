-- Run as MySQL root: mysql -u root -p < scripts/setup-mysql.sql

CREATE DATABASE IF NOT EXISTS jeevanrakshak
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'jeevan'@'localhost' IDENTIFIED BY 'Jeevan@123';
GRANT ALL PRIVILEGES ON jeevanrakshak.* TO 'jeevan'@'localhost';
FLUSH PRIVILEGES;
