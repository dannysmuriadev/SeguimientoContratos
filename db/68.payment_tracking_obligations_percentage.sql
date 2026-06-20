-- =================================================
-- PostgreSQL - Porcentaje de avance en obligaciones del paso Tracking
-- Ejecutar en la base de datos del backend SeguimientoBack
-- =================================================

ALTER TABLE seguimientos.payment_tracking_obligations
    ADD COLUMN IF NOT EXISTS porcentaje integer NULL;

COMMENT ON COLUMN seguimientos.payment_tracking_obligations.porcentaje IS
    'Porcentaje de avance de la obligacion contractual (1-100). 100 implica completada.';

UPDATE seguimientos.payment_tracking_obligations
SET porcentaje = 100
WHERE completado = true
  AND porcentaje IS NULL;
