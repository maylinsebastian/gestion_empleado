-- Tabla empleados
CREATE DATABASE gestion_de_empleados;
USE gestion_de_empleados;

-- Tabla empleados
CREATE TABLE empleado (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    puesto VARCHAR(100),
    salario DECIMAL(10,2)
);

-- Insertar datos de ejemplo en empleados
INSERT INTO empleado (nombre, apellido, email, puesto, salario) VALUES
('Juan', 'Perez', 'juan.perez@empresa.com', 'Desarrollador', 3500.00),
('María', 'Lopez', 'maria.lopez@empresa.com', 'Analista', 3200.00),
('Carlos', 'Ramirez', 'carlos.ramirez@empresa.com', 'Tester', 2800.00),
('Ana', 'Torres', 'ana.torres@empresa.com', 'Gerente', 5000.00);

-- Tabla usuarios
CREATE TABLE usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    roles VARCHAR(50)
);

-- Insertar usuarios (contraseña: "12345" cifrada con BCrypt)
INSERT INTO usuario (username, password, roles) VALUES
('admin', '$2a$10$7Q7ebw1AgnWSjOTexR/.seXCrxO5t6M7hvT54k1K5L2DJV7A7yAJe', 'ADMIN'),
('empleado', '$2a$10$7Q7ebw1AgnWSjOTexR/.seXCrxO5t6M7hvT54k1K5L2DJV7A7yAJe', 'USER');
