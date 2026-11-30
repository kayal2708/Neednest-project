
CREATE DATABASE neednest;
USE neednest;

SHOW DATABASES;


USE neednest;
CREATE TABLE requests (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    item VARCHAR(100) NOT NULL,
    status VARCHAR(30) DEFAULT 'Pending'
);

SELECT * FROM requests;
USE neednest;

INSERT INTO requests (name, item)
VALUES ('Arun', 'Books');