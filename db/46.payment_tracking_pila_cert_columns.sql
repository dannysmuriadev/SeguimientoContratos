ALTER TABLE seguimientos.payment_tracking_step_pila
ADD COLUMN IF NOT EXISTS fecha_certificacion timestamp,
ADD COLUMN IF NOT EXISTS quien_expide varchar(200),
ADD COLUMN IF NOT EXISTS numero_identificacion_expide varchar(50),
ADD COLUMN IF NOT EXISTS tarjeta_profesional varchar(50);
