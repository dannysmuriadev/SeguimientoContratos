ALTER TABLE seguimientos.payment_tracking_step_supervisor_certification
ADD COLUMN IF NOT EXISTS certificacion_3 boolean DEFAULT false;
