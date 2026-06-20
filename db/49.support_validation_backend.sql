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
