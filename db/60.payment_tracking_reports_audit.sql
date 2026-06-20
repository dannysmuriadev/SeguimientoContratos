CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_reports_audit_id_seq
    INCREMENT 1
    START 1
    MINVALUE 1
    NO MAXVALUE
    CACHE 1;

CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_reports_audit (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_reports_audit_id_seq'::regclass),
    report_id integer NOT NULL,
    uniquecode varchar(120) NOT NULL,
    fecha_hora timestamp DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT payment_tracking_reports_audit_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_reports_audit_report_fk FOREIGN KEY (report_id)
        REFERENCES seguimientos.payment_tracking_reports (id) ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS idx_payment_tracking_reports_audit_report_id
    ON seguimientos.payment_tracking_reports_audit USING btree (report_id);

CREATE INDEX IF NOT EXISTS idx_payment_tracking_reports_audit_fecha_hora
    ON seguimientos.payment_tracking_reports_audit USING btree (fecha_hora);
