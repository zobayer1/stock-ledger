CREATE DATABASE stock_ledger DEFAULT CHARACTER SET utf8 DEFAULT COLLATE utf8_unicode_ci;

SET GLOBAL validate_password_policy=LOW;

CREATE USER 'stockadmin'@'localhost' IDENTIFIED BY '2xHCLTYTc9vaCffb';
GRANT ALL PRIVILEGES ON stock_ledger.* TO 'stockadmin'@'localhost';

CREATE USER 'stockadmin'@'%' IDENTIFIED BY '2xHCLTYTc9vaCffb';
GRANT ALL PRIVILEGES ON stock_ledger.* TO 'stockadmin'@'%';

FLUSH PRIVILEGES;