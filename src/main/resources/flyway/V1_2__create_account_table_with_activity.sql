CREATE TABLE IF NOT EXISTS `accounts` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `account_number` varchar(32) COLLATE utf8_unicode_ci NOT NULL,
  `account_details` text COLLATE utf8_unicode_ci,
  `account_status` varchar(16) NOT NULL DEFAULT 'ACTIVE',
  `create_user` int(11) NOT NULL,
  `create_time` timestamp NOT NULL,
  `internal_version` int(11) NOT NULL DEFAULT '1',
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_account_user_id` FOREIGN KEY (`create_user`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci AUTO_INCREMENT=2 ;

CREATE TABLE IF NOT EXISTS `activity_accounts` (
  `activity_id` int(11) NOT NULL AUTO_INCREMENT,
  `account_id` int(11) NOT NULL,
  `account_number` varchar(32) COLLATE utf8_unicode_ci NOT NULL,
  `account_details` text COLLATE utf8_unicode_ci,
  `account_status` varchar(16) NOT NULL,
  `create_user` int(11) NOT NULL,
  `create_time` timestamp NOT NULL,
  `account_version` int(11) NOT NULL,
  `activity_user` int(11) NOT NULL,
  `activity_time` timestamp NOT NULL,
  `activity_action` varchar(16) NOT NULL,
  PRIMARY KEY (`activity_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci AUTO_INCREMENT=2 ;