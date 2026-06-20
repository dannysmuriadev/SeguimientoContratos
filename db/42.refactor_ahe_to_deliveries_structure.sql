-- Refactor AHE step to delivery-based structure
ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_ahe_execution
    ADD COLUMN IF NOT EXISTS analisis_ejecucion text;

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_step_ahe_deliveries_id_seq;

CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_step_ahe_deliveries (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_step_ahe_deliveries_id_seq'::regclass),
    ahe_execution_id integer NOT NULL,
    actividad_kit varchar(150) NOT NULL,
    departamento varchar(120) NOT NULL,
    municipio varchar(120) NOT NULL,
    cantidad integer NOT NULL,
    CONSTRAINT payment_tracking_step_ahe_deliveries_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_step_ahe_deliveries_ahe_fk FOREIGN KEY (ahe_execution_id)
        REFERENCES seguimientos.payment_tracking_step_ahe_execution (id) ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS idx_payment_tracking_step_ahe_deliveries_ahe_execution_id
    ON seguimientos.payment_tracking_step_ahe_deliveries (ahe_execution_id);

-- Remove legacy AHE fields that are no longer used
ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_ahe_execution
    DROP COLUMN IF EXISTS valor_honorarios;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_ahe_execution
    DROP COLUMN IF EXISTS ibc_calculado;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_ahe_execution
    DROP COLUMN IF EXISTS nivel_riesgo_arl;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_ahe_execution
    DROP COLUMN IF EXISTS cotiza_pension;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_ahe_execution
    DROP COLUMN IF EXISTS numero_planilla;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_ahe_execution
    DROP COLUMN IF EXISTS dias_cotizados;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_ahe_execution
    DROP COLUMN IF EXISTS valor_cotizado;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_ahe_execution
    DROP COLUMN IF EXISTS valor_salud;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_ahe_execution
    DROP COLUMN IF EXISTS valor_pension;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_ahe_execution
    DROP COLUMN IF EXISTS valor_arl;

DROP TABLE IF EXISTS seguimientos.payment_tracking_ahe_contributions_comparative;
DROP SEQUENCE IF EXISTS seguimientos.payment_tracking_ahe_contributions_comparative_id_seq;
