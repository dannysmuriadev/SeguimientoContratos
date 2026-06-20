-- Consolidación fuerte: supplementary -> contractor-signature
-- 1) agregar columnas nuevas en contractor-signature
ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_contractor_signature
    ADD COLUMN IF NOT EXISTS documento_soporte_cuenta_id integer;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_contractor_signature
    ADD COLUMN IF NOT EXISTS documento_soporte_ejecucion_id integer;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_contractor_signature
    ADD COLUMN IF NOT EXISTS informe_firmado_id integer;

-- 2) migrar datos desde supplementary cuando exista y haya relación por report_id
DO $$
BEGIN
    IF EXISTS (
        SELECT 1
        FROM information_schema.tables
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_step_supplementary'
    ) THEN
        UPDATE seguimientos.payment_tracking_step_contractor_signature c
        SET documento_soporte_cuenta = COALESCE(c.documento_soporte_cuenta, s.documento_soporte_cuenta),
            documento_soporte_cuenta_id = COALESCE(c.documento_soporte_cuenta_id, s.documento_soporte_cuenta_id),
            documento_soporte_ejecucion = COALESCE(c.documento_soporte_ejecucion, s.documento_soporte_ejecucion),
            documento_soporte_ejecucion_id = COALESCE(c.documento_soporte_ejecucion_id, s.documento_soporte_ejecucion_id),
            informe_firmado = COALESCE(c.informe_firmado, s.informe_firmado),
            informe_firmado_id = COALESCE(c.informe_firmado_id, s.informe_firmado_id),
            fecha_modificacion = CURRENT_TIMESTAMP
        FROM seguimientos.payment_tracking_step_supplementary s
        WHERE c.report_id = s.report_id;
    END IF;
END $$;

-- 3) eliminar columnas antiguas de contractor-signature
ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_contractor_signature
    DROP COLUMN IF EXISTS nombre_contratista;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_contractor_signature
    DROP COLUMN IF EXISTS identificacion_contratista;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_contractor_signature
    DROP COLUMN IF EXISTS fecha_firma;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_contractor_signature
    DROP COLUMN IF EXISTS estado_firma;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_contractor_signature
    DROP COLUMN IF EXISTS observaciones;

-- 4) retirar tablas supplementary
DROP TABLE IF EXISTS seguimientos.payment_tracking_supplementary_documents;
DROP TABLE IF EXISTS seguimientos.payment_tracking_step_supplementary;

DROP SEQUENCE IF EXISTS seguimientos.payment_tracking_supplementary_documents_id_seq;
DROP SEQUENCE IF EXISTS seguimientos.payment_tracking_step_supplementary_id_seq;
