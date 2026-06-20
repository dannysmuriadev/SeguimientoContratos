ALTER TABLE seguimientos.payment_tracking_obligations
    ADD COLUMN IF NOT EXISTS report_id integer;

UPDATE seguimientos.payment_tracking_obligations o
SET report_id = t.report_id
FROM seguimientos.payment_tracking_step_tracking t
WHERE o.tracking_id = t.id
  AND o.report_id IS NULL;

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM information_schema.table_constraints
        WHERE constraint_schema = 'seguimientos'
          AND table_name = 'payment_tracking_obligations'
          AND constraint_name = 'payment_tracking_obligations_report_fk'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_obligations
            ADD CONSTRAINT payment_tracking_obligations_report_fk
            FOREIGN KEY (report_id)
            REFERENCES seguimientos.payment_tracking_reports (id)
            ON DELETE CASCADE;
    END IF;
END
$$;

CREATE INDEX IF NOT EXISTS idx_payment_tracking_obligations_report_id
    ON seguimientos.payment_tracking_obligations (report_id);
