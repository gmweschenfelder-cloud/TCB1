CREATE DATABASE happy_chickens;
use happy_chickens;

CREATE TABLE  jogador (
	id INT PRIMARY KEY,
    dinheiro INT NOT NULL,
    ovosTotais INT NOT NULL,
    fomeGalinhas INT NOT NULL,
    racao INT NOT NULL
);

INSERT INTO jogador (id, dinheiro, ovosTotais, fomeGalinhas, racao) 
VALUES (1, 100, 0, 0, 0);

CREATE TABLE galinhas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    qntOvos INT NOT NULL,
    raca VARCHAR(50) NOT NULL
);
