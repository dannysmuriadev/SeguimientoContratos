-- Reintroduce supplementary step as PILA-like step
CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_step_supplementary_id_seq;

CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_step_supplementary (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_step_supplementary_id_seq'::regclass),
    report_id integer NOT NULL,
    es_afiliado_caja_empleados boolean DEFAULT false,
    tiene_embargos_vigentes boolean DEFAULT false,
    observaciones_periodo_certificado text,
    fecha_creacion timestamp DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion timestamp,
    CONSTRAINT payment_tracking_step_supplementary_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_step_supplementary_report_fk FOREIGN KEY (report_id)
        REFERENCES seguimientos.payment_tracking_reports (id) ON DELETE CASCADE,
    CONSTRAINT uq_payment_tracking_step_supplementary_report UNIQUE (report_id)
);

ALTER TABLE seguimientos.payment_tracking_step_supplementary
    ADD COLUMN IF NOT EXISTS es_afiliado_caja_empleados boolean DEFAULT false;

ALTER TABLE seguimientos.payment_tracking_step_supplementary
    ADD COLUMN IF NOT EXISTS tiene_embargos_vigentes boolean DEFAULT false;

ALTER TABLE seguimientos.payment_tracking_step_supplementary
    ADD COLUMN IF NOT EXISTS observaciones_periodo_certificado text;

-- Nota:
-- La carga inicial desde PILA se elimina para evitar fallo cuando PILA ya no tiene esos campos legacy.
