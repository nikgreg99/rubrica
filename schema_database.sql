CREATE DATABASE IF NOT EXISTS address_book;

USE address_book;

CREATE TABLE IF NOT EXISTS people (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    address VARCHAR(255) NOT NULL,
    telephone VARCHAR(30) NOT NULL,
    age INT NOT NULL
);

INSERT INTO people (first_name, last_name, address, telephone, age)
VALUES
     ('Elon', 'Musk', 'via Tesla 25', '3471234567', 54),
     ('Mark', 'Zuckerberg', 'via Meta 42', '3482345678', 42),
     ('Jeff', 'Bezos', 'via Amazon 15', '3493456789', 62),
     ('Ada', 'Lovelace', 'via degli Algoritmi 7', '3201234567', 36),
     ('Alan', 'Turing', 'via Enigma 3', '3314567890', 41),
     ('Grace', 'Hopper', 'via Cobol 12', '3335678901', 85),
     ('Linus', 'Torvalds', 'via Linux 8', '3346789012', 56),
     ('Dennis', 'Ritchie', 'via Unix 21', '3357890123', 70),
     ('Tim', 'Berners-Lee', 'via Internet 1', '3368901234', 71),
     ('Guido', 'van Rossum', 'via Python 27', '3379012345', 70);
