CREATE TABLE IF NOT EXISTS `ledgers` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `ledger_name` varchar(32) NOT NULL,
  `ledger_details` text DEFAULT NULL,
  `ledger_status` varchar(16) NOT NULL DEFAULT 'OPEN',
  `create_user` int(11) NOT NULL,
  `create_time` timestamp NOT NULL,
  `internal_version` int(11) NOT NULL DEFAULT '1',
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_ledger_user_id` FOREIGN KEY (`create_user`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci AUTO_INCREMENT=2 ;

CREATE TABLE IF NOT EXISTS `activity_ledgers` (
  `activity_id` int(11) NOT NULL AUTO_INCREMENT,
  `ledger_id` int(11) NOT NULL,
  `ledger_name` varchar(32) NOT NULL,
  `ledger_details` text DEFAULT NULL,
  `ledger_status` varchar(16) NOT NULL,
  `activity_user` int(11) NOT NULL,
  `activity_time` timestamp NOT NULL,
  `activity_action` varchar(16) NOT NULL,
  PRIMARY KEY (`activity_id`),
  CONSTRAINT `fk_activity_ledger_user_id` FOREIGN KEY (`activity_user`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 AUTO_INCREMENT=2 ;