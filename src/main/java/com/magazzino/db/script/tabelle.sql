SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- Creazione schema
CREATE SCHEMA IF NOT EXISTS magazzino DEFAULT CHARACTER SET utf8;
USE magazzino;

-- Cliente
CREATE TABLE IF NOT EXISTS Cliente (
  id INT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(45) NOT NULL,
  cognome VARCHAR(45) NOT NULL,
  indirizzo VARCHAR(45) NOT NULL,
  email VARCHAR(45) NOT NULL,
  codice_fiscale VARCHAR(45) NOT NULL,
  telefono VARCHAR(45) NOT NULL,
  numero_carta VARCHAR(45) NOT NULL,
  partitaIVA VARCHAR(45) NOT NULL,
  PRIMARY KEY (id)
) ENGINE=InnoDB;

-- Unità di Misura
CREATE TABLE IF NOT EXISTS UnitaMisura (
  id INT NOT NULL AUTO_INCREMENT,
  descrizione VARCHAR(255) NOT NULL,
  PRIMARY KEY (id)
) ENGINE=InnoDB;

-- Categoria (auto-relazione per sotto-categorie)
CREATE TABLE IF NOT EXISTS Categoria (
  id INT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(45) NOT NULL,
  Categoria_id INT NULL,
  PRIMARY KEY (id),
  INDEX fk_Categoria_Categoria1_idx (Categoria_id),
  CONSTRAINT fk_Categoria_Categoria1
    FOREIGN KEY (Categoria_id)
    REFERENCES Categoria (id)
    ON DELETE CASCADE
    ON UPDATE CASCADE
) ENGINE=InnoDB;

-- Prodotto
CREATE TABLE IF NOT EXISTS Prodotto (
  id INT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(45) NOT NULL,
  prezzo DECIMAL(10,2) NOT NULL,
  descrizione VARCHAR(255) NOT NULL,
  quantità DECIMAL(10,2) NOT NULL,
  UnitaMisura_id INT NOT NULL,
  Categoria_id INT NOT NULL,
  PRIMARY KEY (id),
  INDEX fk_Prodotto_UnitaMisura_idx (UnitaMisura_id),
  INDEX fk_Prodotto_Categoria1_idx (Categoria_id),
  CONSTRAINT fk_Prodotto_UnitaMisura
    FOREIGN KEY (UnitaMisura_id)
    REFERENCES UnitaMisura (id)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
  CONSTRAINT fk_Prodotto_Categoria1
    FOREIGN KEY (Categoria_id)
    REFERENCES Categoria (id)
    ON DELETE CASCADE
    ON UPDATE CASCADE
) ENGINE=InnoDB;

-- Ordine
CREATE TABLE IF NOT EXISTS Ordine (
  id INT NOT NULL AUTO_INCREMENT,
  quantita INT NOT NULL,
  data_ora TIMESTAMP NOT NULL,
  sospeso BOOLEAN NOT NULL,
  Cliente_id INT NOT NULL,
  Prodotto_id INT NOT NULL,
  PRIMARY KEY (id),
  INDEX fk_Ordine_Cliente1_idx (Cliente_id),
  INDEX fk_Ordine_Prodotto1_idx (Prodotto_id),
  CONSTRAINT fk_Ordine_Cliente1
    FOREIGN KEY (Cliente_id)
    REFERENCES Cliente (id)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
  CONSTRAINT fk_Ordine_Prodotto1
    FOREIGN KEY (Prodotto_id)
    REFERENCES Prodotto (id)
    ON DELETE CASCADE
    ON UPDATE CASCADE
) ENGINE=InnoDB;

-- Movimento
CREATE TABLE IF NOT EXISTS Movimento (
  id INT NOT NULL AUTO_INCREMENT,
  tipo VARCHAR(45) NOT NULL,
  data_ora TIMESTAMP NOT NULL,
  descrizione VARCHAR(45) NOT NULL,
  Ordine_id INT NOT NULL,
  PRIMARY KEY (id),
  INDEX fk_Movimento_Ordine1_idx (Ordine_id),
  CONSTRAINT fk_Movimento_Ordine1
    FOREIGN KEY (Ordine_id)
    REFERENCES Ordine (id)
    ON DELETE CASCADE
    ON UPDATE CASCADE
) ENGINE=InnoDB;

-- Ripristina i controlli originali
SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;