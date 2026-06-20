ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_supplementary
    ADD COLUMN IF NOT EXISTS documento_soporte_cuenta_id integer;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_supplementary
    ADD COLUMN IF NOT EXISTS documento_soporte_ejecucion_id integer;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_supplementary
    ADD COLUMN IF NOT EXISTS informe_firmado_id integer;
