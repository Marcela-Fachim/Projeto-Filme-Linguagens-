CREATE DATABASE bd_cinema;

USE bd_cinema;

CREATE TABLE genero (
    id_genero INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255)
);

CREATE TABLE diretor (
    id_diretor INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    nacionalidade VARCHAR(100)
);

CREATE TABLE ator (
    id_ator INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    nacionalidade VARCHAR(100)
);

CREATE TABLE filme (
    id_filme INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    ano INT,
    duracao INT,
    sinopse TEXT,
    nota DOUBLE,

    fk_genero INT NOT NULL,
    fk_diretor INT NOT NULL,

    CONSTRAINT fk_filme_genero
        FOREIGN KEY (fk_genero)
        REFERENCES genero(id_genero),

    CONSTRAINT fk_filme_diretor
        FOREIGN KEY (fk_diretor)
        REFERENCES diretor(id_diretor)
);

CREATE TABLE filme_ator (
    fk_filme INT,
    fk_ator INT,

    PRIMARY KEY (fk_filme, fk_ator),

    FOREIGN KEY (fk_filme)
        REFERENCES filme(id_filme),

    FOREIGN KEY (fk_ator)
        REFERENCES ator(id_ator)
);

CREATE TABLE filme_nacional (
    id_filme INT PRIMARY KEY,
    idioma VARCHAR(100),

    FOREIGN KEY (id_filme)
        REFERENCES filme(id_filme)
);

CREATE TABLE filme_internacional (
    id_filme INT PRIMARY KEY,
    idioma_original VARCHAR(100),

    FOREIGN KEY (id_filme)
        REFERENCES filme(id_filme)
);

CREATE TABLE documentario (
    id_filme INT PRIMARY KEY,
    tema VARCHAR(150),

    FOREIGN KEY (id_filme)
        REFERENCES filme(id_filme)
);
