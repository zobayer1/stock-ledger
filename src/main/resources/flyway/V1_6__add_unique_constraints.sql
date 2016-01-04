ALTER TABLE `ledgers` ADD CONSTRAINT `uk_ledgers_identity` UNIQUE (`ledger_name`, `create_user`);

ALTER TABLE `companies` ADD CONSTRAINT `uk_companies_identity` UNIQUE (`company_code`, `create_user`);

ALTER TABLE `accounts` ADD CONSTRAINT `uk_accounts_identity` UNIQUE (`account_number`, `create_user`);