ALTER TABLE IF EXISTS seguimientos.payment_tracking_reports
    ADD COLUMN IF NOT EXISTS respuesta_autorizacion_firma varchar(500) NULL;
