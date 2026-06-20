-- Extend supplementary step to persist full form payload
ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_supplementary
    ADD COLUMN IF NOT EXISTS autoriza_descuento boolean DEFAULT false;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_supplementary
    ADD COLUMN IF NOT EXISTS valor_descuento numeric(15,2) DEFAULT 0;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_supplementary
    ADD COLUMN IF NOT EXISTS registra_apoyo_supervision boolean DEFAULT false;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_supplementary
    ADD COLUMN IF NOT EXISTS temas_relevantes text;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_supplementary
    ADD COLUMN IF NOT EXISTS detalle_embargo text;

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_supplementary_supports_id_seq;

CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_supplementary_supports (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_supplementary_supports_id_seq'::regclass),
    supplementary_id integer NOT NULL,
    numero_contrato varchar(100) NOT NULL,
    nombre_contratista varchar(255) NOT NULL,
    valor numeric(15,2) DEFAULT 0,
    estado varchar(100),
    porcentaje_ejecucion_fisica numeric(5,2) DEFAULT 0,
    porcentaje_ejecucion_financiera numeric(5,2) DEFAULT 0,
    observaciones text,
    CONSTRAINT payment_tracking_supplementary_supports_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_supplementary_supports_supp_fk FOREIGN KEY (supplementary_id)
        REFERENCES seguimientos.payment_tracking_step_supplementary (id) ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS idx_payment_tracking_supplementary_supports_supplementary_id
    ON seguimientos.payment_tracking_supplementary_supports (supplementary_id);
