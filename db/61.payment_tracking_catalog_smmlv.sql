CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_catalog_smmlv_id_seq;

CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_catalog_smmlv (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_catalog_smmlv_id_seq'::regclass),
    anio integer NOT NULL,
    monto numeric(14,2) NOT NULL,
    CONSTRAINT payment_tracking_catalog_smmlv_pkey PRIMARY KEY (id),
    CONSTRAINT uq_payment_tracking_catalog_smmlv_anio UNIQUE (anio)
);

CREATE INDEX IF NOT EXISTS idx_payment_tracking_catalog_smmlv_anio
    ON seguimientos.payment_tracking_catalog_smmlv (anio);
insert into seguimientos.payment_tracking_catalog_smmlv(anio,monto) values ('2025',1300000);
insert into seguimientos.payment_tracking_catalog_smmlv(anio,monto) values ('2026',1500000);