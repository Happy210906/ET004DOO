DROP TABLE clientes CASCADE CONSTRAINT;
DROP TABLE dispositivos CASCADE CONSTRAINT;

-- Creación tabla clientes
CREATE TABLE clientes (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    rut VARCHAR2(12) UNIQUE NOT NULL,
    nombre VARCHAR2(50) NOT NULL,
    apellido VARCHAR2(50) NOT NULL,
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
    camara_mp NUMBER(3) CHECK (camara_mp BETWEEN 50 AND 400),
    -- Elementos consola
    cantidad_controles NUMBER(1) CHECK (cantidad_controles BETWEEN 1 AND 4),
    juego_incluido CHAR(1) CHECK (juego_incluido IN ('S', 'N')),
    id_cliente NUMBER REFERENCES clientes(id)
);

-- Creación de entidades
INSERT INTO clientes(rut, nombre, apellido, telefono, correo) VALUES ('11.111.111-1', 'Marco','Orellana','+6399888766','mac.or@hotmail.pe'); 
INSERT INTO clientes(rut, nombre, apellido, telefono, correo) VALUES ('22.333.444-5', 'Matias','Flores','+56998877762','matias.flo@gmail.com');
INSERT INTO clientes(rut, nombre, apellido, telefono, correo) VALUES ('33.666.999-K', 'Franco','Peña','+5677744443','franco_p@yahoo.cl');
INSERT INTO CLIENTES(RUT,NOMBRE,APELLIDO,TELEFONO,CORREO) VALUES ('19.949.323-7','Sebastian','Carrasco','+5133213131','PeruanoGOD1003@gmail:com');

INSERT INTO dispositivos (codigo, tipo, marca, modelo, estado, precio_reparacion, tiempo_dias, costo_pieza, tarjeta_grafica, ram_gb, id_cliente) VALUES ('D001', 'NOTEBOOK', 'Lenovo', 'LOQ AX15', 'Recibido' ,40000, 3, 20000, 'Intel Core i7', 16, 3);
INSERT INTO dispositivos (codigo, tipo, marca, modelo, estado, precio_reparacion, tiempo_dias, costo_pieza, almacenamiento_gb, camara_mp, id_cliente) VALUES ('D002', 'SMARTPHONE', 'IPhone', '14 Pro Max', 'Entregado', 50000, 4, 25000, 256, 50, 2);
INSERT INTO dispositivos (codigo, tipo, marca, modelo, estado, precio_reparacion, tiempo_dias, costo_pieza, cantidad_controles, juego_incluido, id_cliente) VALUES ('D003', 'CONSOLA', 'PlayStation', '3 Slim', 'Reparado', 20000, 3, 15000, 2, 'N', 1);
INSERT INTO DISPOSITIVOS (CODIGO,TIPO,MARCA,MODELO,ESTADO,PRECIO_REPARACION,TIEMPO_DIAS,COSTO_PIEZA,CANTIDAD_CONTROLES,JUEGO_INCLUIDO,ID_CLIENTE) VALUES ('DOO4','CONSOLA','PlayStation','3 Slim','Reparado',4000,5,80000,2,'S',4);
-- Confirmación
COMMIT;

-- Mostrar todas las tablas
SELECT * FROM clientes;
SELECT * FROM dispositivos;
SELECT search_condition FROM user_constraints WHERE constraint_name = 'SYS_C008614';