-- =============================================================================
-- 67.payment_tracking_and_legacy_foreign_keys.sql
-- =============================================================================
-- Propósito
--   Añadir de forma idempotente las claves foráneas del esquema seguimientos que
--   son claras en el modelo JPA / comentarios de columna pero no aparecen como
--   CONSTRAINT en los scripts de estructura del repositorio.
--
-- Prerrequisitos
--   - PostgreSQL (sintaxis DO $$ / information_schema).
--   - Esquema seguimientos y tablas referenciadas ya creados (secuencias/PK).
--   - Ejecutar después de los scripts base de payment-tracking (p. ej. 35, 37,
--     43.step1_migration, 49/51, 52, 54, 60, etc.).
--
-- Idempotencia
--   Cada FK solo se crea si no existe una restricción con el mismo nombre en
--   information_schema.table_constraints (equivalente conceptual a comprobar
--   sys.foreign_keys en SQL Server).
--
-- FK ya definidas en DDL del repo (referencia; este archivo NO las recrea)
--   Ver principalmente db/35.payment_tracking_infra.sql:
--     payment_tracking_step_tracking_report_fk
--     payment_tracking_obligations_tracking_fk
--     payment_tracking_step_retention_report_fk
--     payment_tracking_retention_deductions_retention_fk
--     payment_tracking_step_ahe_execution_report_fk
--     payment_tracking_step_ahe_deliveries_ahe_fk
--     payment_tracking_step_pila_report_fk
--     payment_tracking_step_supplementary_report_fk
--     payment_tracking_supplementary_supports_supp_fk
--     payment_tracking_step_contractor_signature_report_fk
--     payment_tracking_step_supervisor_certification_report_fk
--     payment_tracking_support_validation_admin_header_report_fk
--     payment_tracking_support_validation_ungrd_details_header_fk
--     payment_tracking_support_validation_spgr_details_header_fk
--     payment_tracking_support_validation_approvals_report_fk
--   db/37.payment_tracking_obligations_report_relation.sql:
--     payment_tracking_obligations_report_fk  (report_id -> payment_tracking_reports, ON DELETE CASCADE)
--   db/43.step1_migration.sql:
--     fk_execution_locations_tracking  (tracking_id -> payment_tracking_step_tracking, ON DELETE CASCADE)
--   db/52.payment_tracking_ahe_catalogs.sql:
--     payment_tracking_catalog_municipalities_department_fk
--   db/54.supervisor_certifications_dynamic_catalog.sql:
--     payment_tracking_supervisor_certification_items_report_fk
--     payment_tracking_supervisor_certification_items_catalog_fk
--   db/36.payment_tracking_contractor_documents.sql / db/48.contractor_signature_documents_report_master.sql:
--     payment_tracking_contractor_signature_documents_report_fk
--   db/60.payment_tracking_reports_audit.sql:
--     payment_tracking_reports_audit_report_fk
--
-- Nota — rutas múltiples de ON DELETE CASCADE
--   La tabla payment_tracking_obligations referencia tanto payment_tracking_step_tracking
--   (tracking_id, CASCADE en 35) como payment_tracking_reports (report_id, CASCADE en 37).
--   Al eliminar un informe, ambas rutas pueden alcanzar obligaciones; los scripts del
--   repo ya fijaron CASCADE en ambas. Este archivo no modifica ese comportamiento.
--   Si en otro SGBD hubiera restricciones por «múltiples rutas de cascada», habría que
--   unificar acciones (p. ej. NO ACTION en report_id y confiar solo en tracking_id)
--   como decisión de modelo aparte.
--
-- Exclusiones explícitas (no se crean FK aquí)
--   - contrato_id / idcontrato / campos similares hacia contratos fuera del esquema
--     seguimientos (identificador de negocio o tabla maestra no presente localmente).
--   - payment_tracking_support_validation_* .budget_use_id, bpin_code, rubro_code como
--     códigos de negocio (texto); payment_tracking_catalog_spgr_bpins es catálogo por code,
--     sin columna normalizada *_catalog_id en el DDL revisado.
--   - seguimientos_detalles.id_obligacion: entidad legacy sin anotación @ManyToOne ni DDL
--     que lo una a contract_obligations u otra tabla; puede no ser siempre FK estable.
--   - payment_tracking_step_contractor_signature.documento_*_id / informe_firmado_id y
--     payment_tracking_contractor_signature_documents.external_document_id: IDs de repositorio
--     / servicio de documentos, no PK locales en seguimientos.
--   - payment_tracking_reports.tipo_pago (varchar) vs tbl_tipos_pago_seguimiento: el modelo
--     usa texto; no hay FK en scripts ni en entidades.
--
-- =============================================================================

-- -----------------------------------------------------------------------------
-- NUEVA (respecto al DDL agregado en scripts numerados hasta 66): detalle admin
-- legacy de validación de apoyos -> informe maestro.
-- Alineación: comentarios en db/66.payment_tracking_column_comments.sql y entidad
-- PaymentTrackingSupportValidationAdminDetail (report_id).
-- -----------------------------------------------------------------------------
DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM information_schema.table_constraints
        WHERE constraint_schema = 'seguimientos'
          AND table_name = 'payment_tracking_support_validation_admin_details'
          AND constraint_name = 'payment_tracking_support_validation_admin_details_report_fk'
          AND constraint_type = 'FOREIGN KEY'
    ) THEN
        ALTER TABLE seguimientos.payment_tracking_support_validation_admin_details
            ADD CONSTRAINT payment_tracking_support_validation_admin_details_report_fk
            FOREIGN KEY (report_id)
            REFERENCES seguimientos.payment_tracking_reports (id)
            ON DELETE CASCADE;
    END IF;
END
$$;

-- -----------------------------------------------------------------------------
-- NUEVA: modelo legacy SeguimientosDetalles -> cabecera seguimientos (id_seguimiento).
-- JPA: SeguimientosDetalles.idSeguimiento; comentarios en db/66.*.
-- ON DELETE CASCADE: coherente con borrado en cascada del flujo payment-tracking;
--   si se prefiere impedir borrar cabecera con detalles, cambiar a NO ACTION.
-- Requiere tabla seguimientos.seguimientos con PK (id).
-- -----------------------------------------------------------------------------
DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM information_schema.table_constraints
        WHERE constraint_schema = 'seguimientos'
          AND table_name = 'seguimientos_detalles'
          AND constraint_name = 'seguimientos_detalles_id_seguimiento_fk'
          AND constraint_type = 'FOREIGN KEY'
    ) THEN
        ALTER TABLE seguimientos.seguimientos_detalles
            ADD CONSTRAINT seguimientos_detalles_id_seguimiento_fk
            FOREIGN KEY (id_seguimiento)
            REFERENCES seguimientos.seguimientos (id)
            ON DELETE CASCADE;
    END IF;
END
$$;

-- -----------------------------------------------------------------------------
-- NUEVA: SeguimientosOblicaciones.estado_seguimiento -> catálogo de estados (PK id).
-- JPA: @ManyToOne EstadosSeguimientosContratos en columna estado_seguimiento.
-- ON DELETE NO ACTION: protege catálogo; evita borrados en cascada desde estados.
-- -----------------------------------------------------------------------------
DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM information_schema.table_constraints
        WHERE constraint_schema = 'seguimientos'
          AND table_name = 'seguimientos'
          AND constraint_name = 'seguimientos_estado_seguimiento_fk'
          AND constraint_type = 'FOREIGN KEY'
    ) THEN
        ALTER TABLE seguimientos.seguimientos
            ADD CONSTRAINT seguimientos_estado_seguimiento_fk
            FOREIGN KEY (estado_seguimiento)
            REFERENCES seguimientos.tbl_estados_seguimientos_contratos (id)
            ON DELETE NO ACTION;
    END IF;
END
$$;

-- =============================================================================
-- Validación recomendada antes/después de ejecutar (datos huérfanos)
-- =============================================================================
-- Detalle admin -> informes inexistentes:
--   SELECT d.*
--   FROM seguimientos.payment_tracking_support_validation_admin_details d
--   WHERE d.report_id IS NOT NULL
--     AND NOT EXISTS (
--       SELECT 1 FROM seguimientos.payment_tracking_reports r WHERE r.id = d.report_id
--     );
--
-- Detalles legacy -> cabeceras inexistentes:
--   SELECT sd.*
--   FROM seguimientos.seguimientos_detalles sd
--   WHERE sd.id_seguimiento IS NOT NULL
--     AND NOT EXISTS (
--       SELECT 1 FROM seguimientos.seguimientos s WHERE s.id = sd.id_seguimiento
--     );
--
-- Seguimientos -> estado inexistente:
--   SELECT s.*
--   FROM seguimientos.seguimientos s
--   WHERE s.estado_seguimiento IS NOT NULL
--     AND NOT EXISTS (
--       SELECT 1 FROM seguimientos.tbl_estados_seguimientos_contratos e
--       WHERE e.id = s.estado_seguimiento
--     );
--
-- Si alguna consulta devuelve filas, corregir datos antes de aplicar la FK correspondiente.
-- =============================================================================
