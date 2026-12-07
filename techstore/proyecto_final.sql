-- Creación tabla clientes
CREATE TABLE clientes (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    rut VARCHAR2(12) UNIQUE NOT NULL,
    nombres VARCHAR2(50) NOT NULL,
    apellidos VARCHAR2(50) NOT NULL,
    telefono VARCHAR2(15) NOT NULL,
    correo VARCHAR2(50) UNIQUE NOT NULL
);
-- Creación tabla dispositivos
CREATE TABLE dispositivos (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    codigo VARCHAR2(6) UNIQUE NOT NULL,
    tipo VARCHAR2(10) NOT NULL CHECK (tipo IN ('NOTEBOOK', 'SMARTPHONE', 'CONSOLA')),
    marca VARCHAR2(30) NOT NULL,
    modelo VARCHAR2(30) NOT NULL,
    estado VARCHAR2(9) NOT NULL CHECK (estado IN ('Recibido', 'Reparado', 'Entregado')),
    precio_reparacion NUMBER(6) NOT NULL CHECK (precio_reparacion BETWEEN 1000 AND 999999),
    tiempo_dias NUMBER(2) NOT NULL CHECK (tiempo_dias BETWEEN 0 AND 30),
    costo_pieza NUMBER(6) NOT NULL CHECK (costo_pieza BETWEEN 10000 AND 999999),
    -- Elementos notebook
    tarjeta_grafica VARCHAR2(100),
    ram_gb NUMBER(2) CHECK (ram_gb BETWEEN 16 AND 64),
    -- Elementos smartphone
    almacenamiento_gb NUMBER(3) CHECK (almacenamiento_gb BETWEEN 8 AND 256),
    camara_mp NUMBER(3) CHECK (almacenamiento_gb BETWEEN 50 AND 400),
    -- Elementos consola
    cantidad_controles NUMBER(1) CHECK (cantidad_controles BETWEEN 1 AND 4),
    juego_incluido CHAR(1) CHECK (juego_incluido IN ('S', 'N')),
    id_cliente NUMBER REFERENCES clientes(id)
);
-- Creación de entidades

-- Confirmación
COMMIT;
-- Mostrar todas las tablas
SELECT * FROM clientes;

SELECT * FROM dispositivos;