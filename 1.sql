CREATE DATABASE IF NOT EXISTS crud_repuestos;

USE crud_repuestos;

CREATE TABLE IF NOT EXISTS repuestos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    marca VARCHAR(50) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    imagen VARCHAR(255) NOT NULL
);

INSERT INTO repuestos (nombre, marca, precio, imagen)

SELECT * FROM repuestos;
   