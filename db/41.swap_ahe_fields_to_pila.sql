-- Move AHE-like structure to PILA step table
ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_pila
    ADD COLUMN IF NOT EXISTS valor_honorarios numeric(15,2);

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_pila
    ADD COLUMN IF NOT EXISTS ibc_calculado numeric(15,2);

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_pila
    ADD COLUMN IF NOT EXISTS nivel_riesgo_arl varchar(50);

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_pila
    ADD COLUMN IF NOT EXISTS cotiza_pension boolean DEFAULT true;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_pila
    ADD COLUMN IF NOT EXISTS numero_planilla varchar(50);

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_pila
    ADD COLUMN IF NOT EXISTS dias_cotizados integer;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_pila
    ADD COLUMN IF NOT EXISTS valor_cotizado numeric(15,2);

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_pila
    ADD COLUMN IF NOT EXISTS valor_salud numeric(15,2) DEFAULT 0;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_pila
    ADD COLUMN IF NOT EXISTS valor_pension numeric(15,2) DEFAULT 0;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_pila
    ADD COLUMN IF NOT EXISTS valor_arl numeric(15,2) DEFAULT 0;

DO $$
BEGIN
    IF EXISTS (
        SELECT 1
        FROM information_schema.tables
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_step_ahe_execution'
    ) THEN
        UPDATE seguimientos.payment_tracking_step_pila p
        SET valor_honorarios = COALESCE(p.valor_honorarios, a.valor_honorarios),
            ibc_calculado = COALESCE(p.ibc_calculado, a.ibc_calculado),
            nivel_riesgo_arl = COALESCE(p.nivel_riesgo_arl, a.nivel_riesgo_arl),
            cotiza_pension = COALESCE(p.cotiza_pension, a.cotiza_pension),
            numero_planilla = COALESCE(p.numero_planilla, a.numero_planilla),
            dias_cotizados = COALESCE(p.dias_cotizados, a.dias_cotizados),
            valor_cotizado = COALESCE(p.valor_cotizado, a.valor_cotizado),
            valor_salud = COALESCE(p.valor_salud, a.valor_salud),
            valor_pension = COALESCE(p.valor_pension, a.valor_pension),
            valor_arl = COALESCE(p.valor_arl, a.valor_arl),
            fecha_modificacion = CURRENT_TIMESTAMP
        FROM seguimientos.payment_tracking_step_ahe_execution a
        WHERE p.report_id = a.report_id;
    END IF;
END $$;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_pila
    DROP COLUMN IF EXISTS es_afiliado_caja_empleados;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_pila
    DROP COLUMN IF EXISTS tiene_embargos_vigentes;

ALTER TABLE IF EXISTS seguimientos.payment_tracking_step_pila
    DROP COLUMN IF EXISTS observaciones_periodo_certificado;
