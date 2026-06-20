ALTER TABLE IF EXISTS seguimientos.payment_tracking_reports
    ADD COLUMN IF NOT EXISTS download_uniquecode_control varchar(120) NULL;

CREATE INDEX IF NOT EXISTS idx_payment_tracking_reports_download_uniquecode_control
    ON seguimientos.payment_tracking_reports USING btree (download_uniquecode_control);
