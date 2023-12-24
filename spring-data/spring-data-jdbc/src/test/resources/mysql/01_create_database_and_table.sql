CREATE DATABASE test_spring_data_jdbc;

CREATE TABLE person
(
    id   BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    age  INT
);
