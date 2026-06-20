ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_supervisor_certification 
ADD COLUMN IF NOT EXISTS archivo_supervisor_id integer NULL;