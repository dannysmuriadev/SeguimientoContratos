ALTER TABLE IF EXISTS seguimientos.payment_tracking_reports
    ADD COLUMN IF NOT EXISTS exe_code varchar(255) NULL;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_reports
    ADD COLUMN IF NOT EXISTS signature_code varchar(255) NULL;
