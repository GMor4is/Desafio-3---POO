CREATE DATABASE IF NOT EXISTS estoque;
USE estoque;


CREATE TABLE IF NOT EXISTS produto (
    codigo INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    quantidade INT NOT NULL CHECK (quantidade >= 0)

);