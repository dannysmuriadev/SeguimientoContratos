ALTER TABLE IF EXISTS seguimientos.payment_tracking_contractor_signature_documents
    ADD COLUMN IF NOT EXISTS external_document_id int4 NULL;

CREATE INDEX IF NOT EXISTS idx_payment_tracking_contractor_signature_documents_external_document_id
    ON seguimientos.payment_tracking_contractor_signature_documents USING btree (external_document_id);
