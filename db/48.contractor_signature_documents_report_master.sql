ALTER TABLE IF EXISTS seguimientos.payment_tracking_contractor_signature_documents
    ADD COLUMN IF NOT EXISTS report_id integer;

UPDATE seguimientos.payment_tracking_contractor_signature_documents d
SET report_id = cs.report_id
FROM seguimientos.payment_tracking_step_contractor_signature cs
WHERE d.contractor_signature_id = cs.id
  AND d.report_id IS NULL;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_contractor_signature_documents
    DROP CONSTRAINT IF EXISTS payment_tracking_contractor_signature_documents_cs_fk;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_contractor_signature_documents
    ADD CONSTRAINT payment_tracking_contractor_signature_documents_report_fk
    FOREIGN KEY (report_id) REFERENCES seguimientos.payment_tracking_reports (id) ON DELETE CASCADE;

CREATE INDEX IF NOT EXISTS idx_payment_tracking_contractor_signature_documents_report_id
    ON seguimientos.payment_tracking_contractor_signature_documents (report_id);

CREATE INDEX IF NOT EXISTS idx_payment_tracking_contractor_signature_documents_report_tipo
    ON seguimientos.payment_tracking_contractor_signature_documents (report_id, tipo_documento);

CREATE UNIQUE INDEX IF NOT EXISTS uq_payment_tracking_contractor_signature_documents_report_route
    ON seguimientos.payment_tracking_contractor_signature_documents (report_id, tipo_documento, ruta_archivo);

DROP INDEX IF EXISTS seguimientos.idx_payment_tracking_contractor_signature_documents_cs_id;
DROP INDEX IF EXISTS seguimientos.idx_payment_tracking_contractor_signature_documents_cs_tipo;
DROP INDEX IF EXISTS seguimientos.uq_payment_tracking_contractor_signature_documents_route;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_contractor_signature_documents
    DROP COLUMN IF EXISTS contractor_signature_id;
