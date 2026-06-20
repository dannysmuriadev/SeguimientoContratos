CREATE SEQUENCE IF NOT EXISTS seguimientos.tbl_tipos_pago_seguimiento_id_seq
    INCREMENT 1
    START 1
    MINVALUE 1
    NO MAXVALUE
    CACHE 1;

CREATE TABLE IF NOT EXISTS seguimientos.tbl_tipos_pago_seguimiento (
    id integer NOT NULL DEFAULT nextval('seguimientos.tbl_tipos_pago_seguimiento_id_seq'::regclass),
    nombre varchar(200) NOT NULL,
    estado boolean NOT NULL DEFAULT true,
    orden integer NOT NULL DEFAULT 0,
    CONSTRAINT tbl_tipos_pago_seguimiento_pkey PRIMARY KEY (id),
    CONSTRAINT uq_tbl_tipos_pago_seguimiento_nombre UNIQUE (nombre)
);

INSERT INTO seguimientos.tbl_tipos_pago_seguimiento (nombre, estado, orden) VALUES
    ('Primer Pago', true, 1),
    ('Pago Intermedio', true, 2),
    ('Último Pago', true, 3),
    ('Pago Único', true, 4),
    ('Anticipo', true, 5),
    ('Pago contra Terminación Anticipada', true, 6)
ON CONFLICT (nombre) DO NOTHING;
