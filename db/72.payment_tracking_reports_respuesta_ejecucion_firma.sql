ALTER TABLE IF EXISTS seguimientos.payment_tracking_reports
    ADD COLUMN IF NOT EXISTS respuesta_ejecucion_firma varchar(1000);
