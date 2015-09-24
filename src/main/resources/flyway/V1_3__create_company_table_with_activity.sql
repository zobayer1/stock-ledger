CREATE TABLE IF NOT EXISTS `companies` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `company_name` varchar(32) COLLATE utf8_unicode_ci DEFAULT NULL,
  `company_code` varchar(32) COLLATE utf8_unicode_ci NOT NULL,
  `company_status` varchar(16) NOT NULL DEFAULT 'ACTIVE',
  `create_user` int(11) NOT NULL,
  `create_time` timestamp NOT NULL,
  `internal_version` int(11) NOT NULL DEFAULT '1',
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_company_user_id` FOREIGN KEY (`create_user`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci AUTO_INCREMENT=2 ;

CREATE TABLE IF NOT EXISTS `activity_companies` (
  `activity_id` int(11) NOT NULL AUTO_INCREMENT,
  `company_id` int(11) NOT NULL,
  `company_name` varchar(32) COLLATE utf8_unicode_ci DEFAULT NULL,
  `company_code` varchar(32) COLLATE utf8_unicode_ci NOT NULL,
  `company_status` varchar(16) NOT NULL,
  `create_user` int(11) NOT NULL,
  `create_time` timestamp NOT NULL,
  `company_version` int(11) NOT NULL,
  `activity_user` int(11) NOT NULL,
  `activity_time` int(11) NOT NULL,
  `activity_action` varchar(16) COLLATE utf8_unicode_ci NOT NULL,
  PRIMARY KEY (`activity_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci AUTO_INCREMENT=2 ;
