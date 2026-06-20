ALTER TABLE seguimientos.payment_tracking_execution_locations
    ADD COLUMN IF NOT EXISTS contrato_id varchar(50);

UPDATE seguimientos.payment_tracking_execution_locations loc
SET contrato_id = rep.contrato_id
FROM seguimientos.payment_tracking_step_tracking trk
JOIN seguimientos.payment_tracking_reports rep ON rep.id = trk.report_id
WHERE loc.tracking_id = trk.id
  AND (loc.contrato_id IS NULL OR btrim(loc.contrato_id) = '');

CREATE INDEX IF NOT EXISTS idx_payment_tracking_execution_locations_contrato_id
    ON seguimientos.payment_tracking_execution_locations (contrato_id);
