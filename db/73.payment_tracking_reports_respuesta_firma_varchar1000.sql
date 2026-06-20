ALTER TABLE IF EXISTS seguimientos.payment_tracking_reports
    ALTER COLUMN respuesta_autorizacion_firma TYPE varchar(1000);

ALTER TABLE IF EXISTS seguimientos.payment_tracking_reports
    ALTER COLUMN respuesta_ejecucion_firma TYPE varchar(1000);
