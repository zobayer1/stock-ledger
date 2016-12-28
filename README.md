# STOCK-LEDGER #

This README documents whatever steps are necessary to get the application up and running.

### Project summery ###

* Lightweight web application for book keeping stock market transactions.
* Version 1.0.1-SNAPSHOT

### Development SDK and Runtime ###

* JDK 1.8
* Tomcat 8

### Development technologies ###

* [Spring Framework](https://projects.spring.io/spring-framework/)
* [Spring Data JPA](http://projects.spring.io/spring-data-jpa/)
* [Spring Security](https://projects.spring.io/spring-security/)
* [Thymeleaf Template Engine](http://www.thymeleaf.org/)
* [Flyway DB Migration](https://flywaydb.org/)

### Setup and deployment ###

* Summary of set up
* Configuration
    * JDK 1.8 needs to be installed
    * Maven build system required
* Dependencies
    * Read the **dependencies** section of pom.xml file
* Database configuration
    * Make sure `lower_case_table_names = 1` under [mysqld] in /etc/mysql/mysql.conf.d/mysqld.cnf 
    * To initialize the database, run the sql queries from the file: ./src/main/resources/schema/init.sql
    * Other tables will be created on application startup automatically by Flyway
    * To remove everything, run the queries from ./src/main/resources/schema/cleanup.sql and drop database
* Deployment instructions
    * Deploy the war file to an application server that runs on JDK 1.8 like Tomcat 8

### Implemented features ###

* User authentication
* TBA

### Upcoming features ###

* TBA

### Contact me ###

* Zobayer Hasan <zobayer1@gmail.com>