CREATE DATABASE clientes_db;
CREATE DATABASE cuentas_db;


-- =====================================================================================
        -- clientes_db
-- =====================================================================================
        \connect clientes_db

CREATE TABLE persona (
        id             uuid         PRIMARY KEY,
        nombre         varchar(100) NOT NULL,
genero         varchar(20)  NOT NULL,
edad           integer,
identificacion varchar(20)  NOT NULL UNIQUE,
direccion      varchar(200) NOT NULL,
telefono       varchar(15)  NOT NULL,
CONSTRAINT ck_persona_genero CHECK (genero IN ('MASCULINO', 'FEMENINO', 'OTRO'))
        );


CREATE TABLE cliente (
        cliente_id uuid         PRIMARY KEY REFERENCES persona (id),
contrasena varchar(100) NOT NULL,
estado     boolean      NOT NULL
);



INSERT INTO persona (id, nombre, genero, edad, identificacion, direccion, telefono) VALUES
    ('00000000-0000-4000-8000-000000000001', 'Jose Lema',         'MASCULINO', NULL, '1700000001', 'Otavalo sn y principal',   '098254785'),
        ('00000000-0000-4000-8000-000000000002', 'Marianela Montalvo', 'FEMENINO',  NULL, '1700000002', 'Amazonas y NNUU',         '097548965'),
        ('00000000-0000-4000-8000-000000000003', 'Juan Osorio',       'MASCULINO', NULL, '1700000003', '13 junio y Equinoccial',  '098874587');

INSERT INTO cliente (cliente_id, contrasena, estado) VALUES
    ('00000000-0000-4000-8000-000000000001', '$2a$10$KrUXbwgh3H6TVu.DCIjKuuW.N32I5FGfxtKJ.g5Kceg3uUYdLXIoK', true),
            ('00000000-0000-4000-8000-000000000002', '$2a$10$3kGyn2n3sbsaYVBemchGi.VGoyIZJdyk.CGKBk3dqu7fgvHSm9qBa', true),
            ('00000000-0000-4000-8000-000000000003', '$2a$10$FG5x7GiT26.sbBbVkumX3uE5M4xZi5pCVf8586UBuhnAW2wfBHQ9G', true);


        -- =====================================================================================
        -- cuentas_db
-- =====================================================================================
        \connect cuentas_db

CREATE TABLE cliente_ref (
        cliente_id     uuid         PRIMARY KEY,
        identificacion varchar(20)  NOT NULL UNIQUE,
nombre         varchar(100) NOT NULL,
estado         boolean      NOT NULL
);

CREATE TABLE cuenta (
        id               uuid          PRIMARY KEY,
        numero_cuenta    varchar(20)   NOT NULL UNIQUE,
tipo_cuenta      varchar(20)   NOT NULL,
saldo_inicial    numeric(19,2) NOT NULL,
saldo_disponible numeric(19,2) NOT NULL,
estado           boolean       NOT NULL,
cliente_id       uuid          NOT NULL REFERENCES cliente_ref (cliente_id),
CONSTRAINT ck_cuenta_tipo           CHECK (tipo_cuenta IN ('AHORROS', 'CORRIENTE')),
CONSTRAINT ck_cuenta_saldo_inicial  CHECK (saldo_inicial >= 0),
CONSTRAINT ck_cuenta_saldo_dispon   CHECK (saldo_disponible >= 0)
);

CREATE TABLE movimiento (
        id              uuid          PRIMARY KEY,
        cuenta_id       uuid          NOT NULL REFERENCES cuenta (id),
fecha           timestamp     NOT NULL,
tipo_movimiento varchar(20)   NOT NULL,
valor           numeric(19,2) NOT NULL,
saldo           numeric(19,2) NOT NULL,
descripcion     varchar(200),
CONSTRAINT ck_movimiento_tipo  CHECK (tipo_movimiento IN ('DEPOSITO', 'RETIRO')),
CONSTRAINT ck_movimiento_valor CHECK (valor <> 0)
);

CREATE INDEX idx_cuenta_cliente       ON cuenta (cliente_id);
CREATE INDEX idx_movimiento_cuenta_fecha ON movimiento (cuenta_id, fecha);   -- reporte F4

INSERT INTO cliente_ref (cliente_id, identificacion, nombre, estado) VALUES
    ('00000000-0000-4000-8000-000000000001', '1700000001', 'Jose Lema',          true),
            ('00000000-0000-4000-8000-000000000002', '1700000002', 'Marianela Montalvo', true),
            ('00000000-0000-4000-8000-000000000003', '1700000003', 'Juan Osorio',        true);

INSERT INTO cuenta (id, numero_cuenta, tipo_cuenta, saldo_inicial, saldo_disponible, estado, cliente_id) VALUES
    ('c0000000-0000-4000-8000-000000000001', '478758', 'AHORROS',   2000.00, 1425.00, true, '00000000-0000-4000-8000-000000000001'),
            ('c0000000-0000-4000-8000-000000000002', '225487', 'CORRIENTE',  100.00,  700.00, true, '00000000-0000-4000-8000-000000000002'),
            ('c0000000-0000-4000-8000-000000000003', '495878', 'AHORROS',      0.00,  150.00, true, '00000000-0000-4000-8000-000000000003'),
            ('c0000000-0000-4000-8000-000000000004', '496825', 'AHORROS',    540.00,    0.00, true, '00000000-0000-4000-8000-000000000002'),
            ('c0000000-0000-4000-8000-000000000005', '585545', 'CORRIENTE', 1000.00, 1000.00, true, '00000000-0000-4000-8000-000000000001');

INSERT INTO movimiento (id, cuenta_id, fecha, tipo_movimiento, valor, saldo, descripcion) VALUES
    ('d0000000-0000-4000-8000-000000000001', 'c0000000-0000-4000-8000-000000000001', '2022-02-08 09:00:00', 'RETIRO',   -575.00, 1425.00, 'Retiro de 575'),
            ('d0000000-0000-4000-8000-000000000002', 'c0000000-0000-4000-8000-000000000002', '2022-02-10 10:00:00', 'DEPOSITO',  600.00,  700.00, 'Deposito de 600'),
            ('d0000000-0000-4000-8000-000000000003', 'c0000000-0000-4000-8000-000000000003', '2022-02-09 11:00:00', 'DEPOSITO',  150.00,  150.00, 'Deposito de 150'),
            ('d0000000-0000-4000-8000-000000000004', 'c0000000-0000-4000-8000-000000000004', '2022-02-08 10:00:00', 'RETIRO',   -540.00,    0.00, 'Retiro de 540');
