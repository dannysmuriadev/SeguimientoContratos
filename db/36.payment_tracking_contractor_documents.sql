CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_contractor_signature_documents_id_seq;

CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_contractor_signature_documents (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_contractor_signature_documents_id_seq'::regclass),
    report_id integer NOT NULL,
    tipo_documento varchar(50) NOT NULL,
    nombre_archivo varchar(255) NOT NULL,
    ruta_archivo varchar(500) NOT NULL,
    tamanio_bytes bigint,
    fecha_carga timestamp DEFAULT CURRENT_TIMESTAMP,
    usuario_carga varchar(100),
    CONSTRAINT payment_tracking_contractor_signature_documents_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_contractor_signature_documents_report_fk FOREIGN KEY (report_id)
        REFERENCES seguimientos.payment_tracking_reports (id) ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS idx_payment_tracking_contractor_signature_documents_report_id
    ON seguimientos.payment_tracking_contractor_signature_documents (report_id);
