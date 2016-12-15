CREATE DATABASE stock_ledger DEFAULT CHARACTER SET utf8 DEFAULT COLLATE utf8_unicode_ci;

CREATE USER 'stockadmin'@'localhost' IDENTIFIED BY '2xHCLTYTc9vaCffb';
GRANT ALL PRIVILEGES ON stock_ledger.* TO 'stockadmin'@'localhost';
FLUSH PRIVILEGES;
