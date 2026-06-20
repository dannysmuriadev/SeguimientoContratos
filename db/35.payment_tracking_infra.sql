CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_reports_id_seq
    INCREMENT 1
    START 1
    MINVALUE 1
    NO MAXVALUE
    CACHE 1;

CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_reports (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_reports_id_seq'::regclass),
    contrato_id varchar(50) NOT NULL,
    codigo varchar(50) UNIQUE,
    estado varchar(20) DEFAULT 'BORRADOR',
    fecha_inicio date,
    fecha_fin date,
    tipo_pago varchar(50),
    numero_pago integer,
    cantidad_total_pagos integer,
    valor_pago numeric(15,2),
    paso_tracking_completado boolean DEFAULT false,
    paso_retention_completado boolean DEFAULT false,
    paso_ahe_completado boolean DEFAULT false,
    paso_pila_completado boolean DEFAULT false,
    paso_supplementary_completado boolean DEFAULT false,
    paso_contractor_signature_completado boolean DEFAULT false,
    paso_supervisor_completado boolean DEFAULT false,
    usuario_creacion varchar(100),
    fecha_creacion timestamp DEFAULT CURRENT_TIMESTAMP,
    usuario_modificacion varchar(100),
    fecha_modificacion timestamp,
    CONSTRAINT payment_tracking_reports_pkey PRIMARY KEY (id)
);

CREATE INDEX IF NOT EXISTS idx_payment_tracking_reports_contrato_id
    ON seguimientos.payment_tracking_reports (contrato_id);
CREATE INDEX IF NOT EXISTS idx_payment_tracking_reports_estado
    ON seguimientos.payment_tracking_reports (estado);
CREATE INDEX IF NOT EXISTS idx_payment_tracking_reports_fecha_creacion
    ON seguimientos.payment_tracking_reports (fecha_creacion);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_step_tracking_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_step_tracking (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_step_tracking_id_seq'::regclass),
    report_id integer NOT NULL,
    fecha_inicio date NOT NULL,
    fecha_fin date NOT NULL,
    tipo_pago varchar(50) NOT NULL,
    numero_pago integer,
    total_pagos integer,
    valor_pago numeric(15,2) NOT NULL,
    es_facturador_electronico boolean DEFAULT false,
    fecha_creacion timestamp DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion timestamp,
    CONSTRAINT payment_tracking_step_tracking_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_step_tracking_report_fk FOREIGN KEY (report_id)
        REFERENCES seguimientos.payment_tracking_reports (id) ON DELETE CASCADE,
    CONSTRAINT uq_payment_tracking_step_tracking_report UNIQUE (report_id)
);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_obligations_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_obligations (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_obligations_id_seq'::regclass),
    tracking_id integer NOT NULL,
    descripcion text NOT NULL,
    actividad text,
    soporte text,
    completado boolean DEFAULT false,
    orden integer DEFAULT 0,
    CONSTRAINT payment_tracking_obligations_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_obligations_tracking_fk FOREIGN KEY (tracking_id)
        REFERENCES seguimientos.payment_tracking_step_tracking (id) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS idx_payment_tracking_obligations_tracking_id
    ON seguimientos.payment_tracking_obligations (tracking_id);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_step_retention_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_step_retention (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_step_retention_id_seq'::regclass),
    report_id integer NOT NULL,
    ingresos_supera_uvt boolean DEFAULT false,
    tiene_soporte_afc boolean DEFAULT false,
    tiene_soporte_pension_voluntaria boolean DEFAULT false,
    tiene_soporte_intereses_vivienda boolean DEFAULT false,
    tiene_soporte_medicina_prepagada boolean DEFAULT false,
    hijos_menores_18 boolean DEFAULT false,
    hijos_18_a_23 boolean DEFAULT false,
    hijos_discapacitados boolean DEFAULT false,
    conyugue_a_cargo boolean DEFAULT false,
    padres_hermanos_a_cargo boolean DEFAULT false,
    observaciones text,
    fecha_creacion timestamp DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion timestamp,
    CONSTRAINT payment_tracking_step_retention_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_step_retention_report_fk FOREIGN KEY (report_id)
        REFERENCES seguimientos.payment_tracking_reports (id) ON DELETE CASCADE,
    CONSTRAINT uq_payment_tracking_step_retention_report UNIQUE (report_id)
);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_retention_deductions_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_retention_deductions (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_retention_deductions_id_seq'::regclass),
    retention_id integer NOT NULL,
    tipo_deduccion varchar(50) NOT NULL,
    monto numeric(15,2) NOT NULL,
    descripcion text,
    CONSTRAINT payment_tracking_retention_deductions_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_retention_deductions_retention_fk FOREIGN KEY (retention_id)
        REFERENCES seguimientos.payment_tracking_step_retention (id) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS idx_payment_tracking_retention_deductions_retention_id
    ON seguimientos.payment_tracking_retention_deductions (retention_id);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_step_ahe_execution_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_step_ahe_execution (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_step_ahe_execution_id_seq'::regclass),
    report_id integer NOT NULL,
    analisis_ejecucion text,
    fecha_creacion timestamp DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion timestamp,
    CONSTRAINT payment_tracking_step_ahe_execution_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_step_ahe_execution_report_fk FOREIGN KEY (report_id)
        REFERENCES seguimientos.payment_tracking_reports (id) ON DELETE CASCADE,
    CONSTRAINT uq_payment_tracking_step_ahe_execution_report UNIQUE (report_id)
);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_step_ahe_deliveries_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_step_ahe_deliveries (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_step_ahe_deliveries_id_seq'::regclass),
    ahe_execution_id integer NOT NULL,
    actividad_kit varchar(150) NOT NULL,
    departamento varchar(120) NOT NULL,
    municipio varchar(120) NOT NULL,
    cantidad integer NOT NULL,
    CONSTRAINT payment_tracking_step_ahe_deliveries_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_step_ahe_deliveries_ahe_fk FOREIGN KEY (ahe_execution_id)
        REFERENCES seguimientos.payment_tracking_step_ahe_execution (id) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS idx_payment_tracking_step_ahe_deliveries_ahe_execution_id
    ON seguimientos.payment_tracking_step_ahe_deliveries (ahe_execution_id);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_step_pila_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_step_pila (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_step_pila_id_seq'::regclass),
    report_id integer NOT NULL,
    valor_honorarios numeric(15,2) NOT NULL,
    ibc_calculado numeric(15,2) NOT NULL,
    nivel_riesgo_arl varchar(50) NOT NULL,
    cotiza_pension boolean DEFAULT true,
    numero_planilla varchar(50) NOT NULL,
    dias_cotizados integer NOT NULL,
    valor_cotizado numeric(15,2) NOT NULL,
    valor_salud numeric(15,2) DEFAULT 0,
    valor_pension numeric(15,2) DEFAULT 0,
    valor_arl numeric(15,2) DEFAULT 0,
    fecha_creacion timestamp DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion timestamp,
    CONSTRAINT payment_tracking_step_pila_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_step_pila_report_fk FOREIGN KEY (report_id)
        REFERENCES seguimientos.payment_tracking_reports (id) ON DELETE CASCADE,
    CONSTRAINT uq_payment_tracking_step_pila_report UNIQUE (report_id)
);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_step_supplementary_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_step_supplementary (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_step_supplementary_id_seq'::regclass),
    report_id integer NOT NULL,
    es_afiliado_caja_empleados boolean DEFAULT false,
    tiene_embargos_vigentes boolean DEFAULT false,
    autoriza_descuento boolean DEFAULT false,
    valor_descuento numeric(15,2) DEFAULT 0,
    registra_apoyo_supervision boolean DEFAULT false,
    temas_relevantes text,
    detalle_embargo text,
    observaciones_periodo_certificado text,
    fecha_creacion timestamp DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion timestamp,
    CONSTRAINT payment_tracking_step_supplementary_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_step_supplementary_report_fk FOREIGN KEY (report_id)
        REFERENCES seguimientos.payment_tracking_reports (id) ON DELETE CASCADE,
    CONSTRAINT uq_payment_tracking_step_supplementary_report UNIQUE (report_id)
);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_supplementary_supports_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_supplementary_supports (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_supplementary_supports_id_seq'::regclass),
    supplementary_id integer NOT NULL,
    numero_contrato varchar(100) NOT NULL,
    nombre_contratista varchar(255) NOT NULL,
    valor numeric(15,2) DEFAULT 0,
    estado varchar(100),
    porcentaje_ejecucion_fisica numeric(5,2) DEFAULT 0,
    porcentaje_ejecucion_financiera numeric(5,2) DEFAULT 0,
    observaciones text,
    CONSTRAINT payment_tracking_supplementary_supports_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_supplementary_supports_supp_fk FOREIGN KEY (supplementary_id)
        REFERENCES seguimientos.payment_tracking_step_supplementary (id) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS idx_payment_tracking_supplementary_supports_supplementary_id
    ON seguimientos.payment_tracking_supplementary_supports (supplementary_id);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_step_contractor_signature_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_step_contractor_signature (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_step_contractor_signature_id_seq'::regclass),
    report_id integer NOT NULL,
    documento_soporte_cuenta varchar(255),
    documento_soporte_cuenta_id integer,
    documento_soporte_ejecucion varchar(255),
    documento_soporte_ejecucion_id integer,
    informe_firmado varchar(255),
    informe_firmado_id integer,
    fecha_creacion timestamp DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion timestamp,
    CONSTRAINT payment_tracking_step_contractor_signature_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_step_contractor_signature_report_fk FOREIGN KEY (report_id)
        REFERENCES seguimientos.payment_tracking_reports (id) ON DELETE CASCADE,
    CONSTRAINT uq_payment_tracking_step_contractor_signature_report UNIQUE (report_id)
);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_step_supervisor_certification_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_step_supervisor_certification (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_step_supervisor_certification_id_seq'::regclass),
    report_id integer NOT NULL,
    nombre_supervisor varchar(200) NOT NULL,
    identificacion_supervisor varchar(50) NOT NULL,
    fecha_certificacion date NOT NULL,
    numero_certificacion varchar(50) NOT NULL,
    estado_certificacion varchar(50) NOT NULL,
    certificacion_1 boolean DEFAULT false,
    certificacion_2 boolean DEFAULT false,
    certificacion_6 boolean DEFAULT false,
    certificacion_7 boolean DEFAULT false,
    certificacion_8 boolean DEFAULT false,
    archivo_supervisor varchar(255),
    comentarios_finales text,
    fecha_creacion timestamp DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion timestamp,
    CONSTRAINT payment_tracking_step_supervisor_certification_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_step_supervisor_certification_report_fk FOREIGN KEY (report_id)
        REFERENCES seguimientos.payment_tracking_reports (id) ON DELETE CASCADE,
    CONSTRAINT uq_payment_tracking_step_supervisor_certification_report UNIQUE (report_id)
);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_support_validation_admin_header_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_support_validation_admin_header (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_support_validation_admin_header_id_seq'::regclass),
    report_id integer NOT NULL UNIQUE,
    unit_executor varchar(80) NOT NULL,
    created_by varchar(100),
    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    updated_by varchar(100),
    updated_at timestamp,
    CONSTRAINT payment_tracking_support_validation_admin_header_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_support_validation_admin_header_report_fk FOREIGN KEY (report_id)
        REFERENCES seguimientos.payment_tracking_reports (id) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS idx_payment_tracking_support_validation_admin_header_report_id
    ON seguimientos.payment_tracking_support_validation_admin_header (report_id);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_support_validation_ungrd_details_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_support_validation_ungrd_details (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_support_validation_ungrd_details_id_seq'::regclass),
    header_id integer NOT NULL,
    rubro_code varchar(150) NOT NULL,
    budget_use_id varchar(150),
    obligated_value numeric(15,2) DEFAULT 0,
    created_by varchar(100),
    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    updated_by varchar(100),
    updated_at timestamp,
    CONSTRAINT payment_tracking_support_validation_ungrd_details_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_support_validation_ungrd_details_header_fk FOREIGN KEY (header_id)
        REFERENCES seguimientos.payment_tracking_support_validation_admin_header (id) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS idx_payment_tracking_support_validation_ungrd_details_header_id
    ON seguimientos.payment_tracking_support_validation_ungrd_details (header_id);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_support_validation_spgr_details_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_support_validation_spgr_details (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_support_validation_spgr_details_id_seq'::regclass),
    header_id integer NOT NULL,
    bpin_code varchar(150) NOT NULL,
    bpin_description varchar(255),
    obligated_value numeric(15,2) DEFAULT 0,
    created_by varchar(100),
    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    updated_by varchar(100),
    updated_at timestamp,
    CONSTRAINT payment_tracking_support_validation_spgr_details_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_support_validation_spgr_details_header_fk FOREIGN KEY (header_id)
        REFERENCES seguimientos.payment_tracking_support_validation_admin_header (id) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS idx_payment_tracking_support_validation_spgr_details_header_id
    ON seguimientos.payment_tracking_support_validation_spgr_details (header_id);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_support_validation_approvals_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_support_validation_approvals (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_support_validation_approvals_id_seq'::regclass),
    report_id integer NOT NULL,
    third_party_id integer NOT NULL,
    support_type_id integer NOT NULL,
    status varchar(30) NOT NULL DEFAULT 'PENDIENTE',
    observation text,
    status_date timestamp,
    created_by varchar(100),
    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    updated_by varchar(100),
    updated_at timestamp,
    CONSTRAINT payment_tracking_support_validation_approvals_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_support_validation_approvals_report_fk FOREIGN KEY (report_id)
        REFERENCES seguimientos.payment_tracking_reports (id) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS idx_payment_tracking_support_validation_approvals_report_id
    ON seguimientos.payment_tracking_support_validation_approvals (report_id);
CREATE UNIQUE INDEX IF NOT EXISTS uq_payment_tracking_support_validation_approvals_role
    ON seguimientos.payment_tracking_support_validation_approvals (report_id, support_type_id, third_party_id);

CREATE SEQUENCE IF NOT EXISTS seguimientos.contract_obligations_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.contract_obligations (
    id integer NOT NULL DEFAULT nextval('seguimientos.contract_obligations_id_seq'::regclass),
    contrato_id varchar(50) NOT NULL,
    codigo varchar(50) NOT NULL,
    descripcion text NOT NULL,
    fecha_creacion timestamp DEFAULT CURRENT_TIMESTAMP,
    usuario_creacion varchar(100),
    CONSTRAINT contract_obligations_pkey PRIMARY KEY (id)
);
CREATE INDEX IF NOT EXISTS idx_contract_obligations_contrato_id
    ON seguimientos.contract_obligations (contrato_id);
