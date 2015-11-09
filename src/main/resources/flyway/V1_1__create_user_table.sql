CREATE TABLE IF NOT EXISTS `users` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(60) COLLATE utf8_unicode_ci NOT NULL,
  `password` varchar(60) NOT NULL,
  `full_name` varchar(32) COLLATE utf8_unicode_ci DEFAULT NULL,
  `email` varchar(32) COLLATE utf8_unicode_ci DEFAULT NULL,
  `join_date` timestamp NOT NULL,
  `dob` timestamp NULL DEFAULT NULL,
  `sex` varchar(16) DEFAULT NULL,
  `status` varchar(16) NOT NULL DEFAULT 'ACTIVE',
  `privilege` varchar(16) NOT NULL DEFAULT 'USER',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_users_username` (`username`),
  UNIQUE KEY `uk_users_email` (`email`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci AUTO_INCREMENT=2 ;

INSERT INTO `users`
  (`id`, `username`, `password`, `full_name`, `email`, `join_date`, `dob`, `sex`, `status`, `privilege`)
VALUES
  (NULL, 'admin', '$2a$10$RELTf1MECyLZW.swi/KnzujTUXOelhl1bymYy84GJ5DNxviWpDuni', 'Administrator', 'admin@stock-ledger.com', NOW(), NULL, NULL, 'ACTIVE', 'ADMIN');
