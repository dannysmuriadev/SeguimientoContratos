ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_contractor_signature
    ALTER COLUMN informe_firmado DROP NOT NULL;

CREATE INDEX IF NOT EXISTS idx_payment_tracking_contractor_signature_documents_report_tipo
    ON seguimientos.payment_tracking_contractor_signature_documents (report_id, tipo_documento);

CREATE UNIQUE INDEX IF NOT EXISTS uq_payment_tracking_contractor_signature_documents_report_route
    ON seguimientos.payment_tracking_contractor_signature_documents (report_id, tipo_documento, ruta_archivo);

INSERT INTO seguimientos.payment_tracking_contractor_signature_documents (
    report_id,
    tipo_documento,
    nombre_archivo,
    ruta_archivo,
    usuario_carga
)
SELECT
    cs.report_id,
    'account_support',
    COALESCE(cs.documento_soporte_cuenta, 'account_support_' || cs.id::text),
    cs.documento_soporte_cuenta,
    'system'
FROM seguimientos.payment_tracking_step_contractor_signature cs
WHERE cs.documento_soporte_cuenta IS NOT NULL
  AND NOT EXISTS (
      SELECT 1
      FROM seguimientos.payment_tracking_contractor_signature_documents d
      WHERE d.report_id = cs.report_id
        AND d.tipo_documento = 'account_support'
        AND d.ruta_archivo = cs.documento_soporte_cuenta
  );

INSERT INTO seguimientos.payment_tracking_contractor_signature_documents (
    report_id,
    tipo_documento,
    nombre_archivo,
    ruta_archivo,
    usuario_carga
)
SELECT
    cs.report_id,
    'execution_support',
    COALESCE(cs.documento_soporte_ejecucion, 'execution_support_' || cs.id::text),
    cs.documento_soporte_ejecucion,
    'system'
FROM seguimientos.payment_tracking_step_contractor_signature cs
WHERE cs.documento_soporte_ejecucion IS NOT NULL
  AND NOT EXISTS (
      SELECT 1
      FROM seguimientos.payment_tracking_contractor_signature_documents d
      WHERE d.report_id = cs.report_id
        AND d.tipo_documento = 'execution_support'
        AND d.ruta_archivo = cs.documento_soporte_ejecucion
  );

INSERT INTO seguimientos.payment_tracking_contractor_signature_documents (
    report_id,
    tipo_documento,
    nombre_archivo,
    ruta_archivo,
    usuario_carga
)
SELECT
    cs.report_id,
    'signed_report',
    COALESCE(cs.informe_firmado, 'signed_report_' || cs.id::text),
    cs.informe_firmado,
    'system'
FROM seguimientos.payment_tracking_step_contractor_signature cs
WHERE cs.informe_firmado IS NOT NULL
  AND NOT EXISTS (
      SELECT 1
      FROM seguimientos.payment_tracking_contractor_signature_documents d
      WHERE d.report_id = cs.report_id
        AND d.tipo_documento = 'signed_report'
        AND d.ruta_archivo = cs.informe_firmado
  );
