DO $$
BEGIN
    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_admin_details'
          AND column_name = 'id_uso_presupuestal'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_admin_details
            RENAME COLUMN id_uso_presupuestal TO budget_use_id;
    END IF;

    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_admin_details'
          AND column_name = 'valor_obligar'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_admin_details
            RENAME COLUMN valor_obligar TO obligated_value;
    END IF;

    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_admin_details'
          AND column_name = 'usuario_creacion'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_admin_details
            RENAME COLUMN usuario_creacion TO created_by;
    END IF;

    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_admin_details'
          AND column_name = 'fecha_creacion'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_admin_details
            RENAME COLUMN fecha_creacion TO created_at;
    END IF;

    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_admin_details'
          AND column_name = 'usuario_modificacion'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_admin_details
            RENAME COLUMN usuario_modificacion TO updated_by;
    END IF;

    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_admin_details'
          AND column_name = 'fecha_modificacion'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_admin_details
            RENAME COLUMN fecha_modificacion TO updated_at;
    END IF;
END $$;

DROP INDEX IF EXISTS seguimientos.uq_payment_tracking_support_validation_admin_details_rubro;
CREATE UNIQUE INDEX IF NOT EXISTS uq_payment_tracking_support_validation_admin_details_rubro
    ON seguimientos.payment_tracking_support_validation_admin_details (report_id, rubro_code, budget_use_id);

DO $$
BEGIN
    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_approvals'
          AND column_name = 'tercero_id'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_approvals
            RENAME COLUMN tercero_id TO third_party_id;
    END IF;

    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_approvals'
          AND column_name = 'tipo_apoyo_id'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_approvals
            RENAME COLUMN tipo_apoyo_id TO support_type_id;
    END IF;

    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_approvals'
          AND column_name = 'estado'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_approvals
            RENAME COLUMN estado TO status;
    END IF;

    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_approvals'
          AND column_name = 'observacion'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_approvals
            RENAME COLUMN observacion TO observation;
    END IF;

    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_approvals'
          AND column_name = 'fecha_estado'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_approvals
            RENAME COLUMN fecha_estado TO status_date;
    END IF;

    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_approvals'
          AND column_name = 'usuario_creacion'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_approvals
            RENAME COLUMN usuario_creacion TO created_by;
    END IF;

    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_approvals'
          AND column_name = 'fecha_creacion'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_approvals
            RENAME COLUMN fecha_creacion TO created_at;
    END IF;

    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_approvals'
          AND column_name = 'usuario_modificacion'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_approvals
            RENAME COLUMN usuario_modificacion TO updated_by;
    END IF;

    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_approvals'
          AND column_name = 'fecha_modificacion'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_approvals
            RENAME COLUMN fecha_modificacion TO updated_at;
    END IF;
END $$;

DROP INDEX IF EXISTS seguimientos.uq_payment_tracking_support_validation_approvals_role;
CREATE UNIQUE INDEX IF NOT EXISTS uq_payment_tracking_support_validation_approvals_role
    ON seguimientos.payment_tracking_support_validation_approvals (report_id, support_type_id, third_party_id);
