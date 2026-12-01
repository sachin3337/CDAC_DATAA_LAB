CREATE DATABASE express_database;

USE express_database;

CREATE TABLE user(
      uid INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(20),
    email VARCHAR(50),
    password VARCHAR(100),
    mobile CHAR(10)
);

INSERT INTO user(name,email,password,mobile) VALUES('anil','anil@gmail.com','anil','9876543210');
INSERT INTO user(name,email,password,mobile) VALUES('mukesh','mukesh@gmail.com','mukesh','9876543211');
INSERT INTO user(name,email,password,mobile) VALUES('ramesh','ramesh@gmail.com','ramesh','9876543212');
INSERT INTO user(name,email,password,mobile) VALUES('suresh','suresh@gmail.com','suresh','9876543213');