CREATE DATABASE IF NOT EXISTS banco;
USE banco;

CREATE TABLE IF NOT EXISTS clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cedula VARCHAR(20) NOT NULL UNIQUE,
    nombre_completo VARCHAR(100) NOT NULL,
    sexo CHAR(1),
    correo VARCHAR(100) NOT NULL,
    profesion VARCHAR(100),
    direccion VARCHAR(200),
    contrasenia VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS cuentas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero_cuenta VARCHAR(30) NOT NULL UNIQUE,
    cedula_cliente VARCHAR(20) NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    saldo DOUBLE NOT NULL,
    activa TINYINT(1) NOT NULL,
    porcentaje_interes DOUBLE,
    limite_credito DOUBLE,
    tipo_credito VARCHAR(50),
    FOREIGN KEY (cedula_cliente) REFERENCES clientes(cedula)
);
