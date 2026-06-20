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

INSERT INTO seguimientos.payment_tracking_support_validation_admin_header (
    report_id, unit_executor, created_by, created_at, updated_by, updated_at
)
SELECT DISTINCT
    d.report_id,
    COALESCE(NULLIF(d.unit_executor, ''), 'UNGRD') AS unit_executor,
    d.created_by,
    COALESCE(d.created_at, CURRENT_TIMESTAMP),
    d.updated_by,
    d.updated_at
FROM seguimientos.payment_tracking_support_validation_admin_details d
WHERE NOT EXISTS (
    SELECT 1
    FROM seguimientos.payment_tracking_support_validation_admin_header h
    WHERE h.report_id = d.report_id
);

INSERT INTO seguimientos.payment_tracking_support_validation_spgr_details (
    header_id, bpin_code, bpin_description, obligated_value, created_by, created_at, updated_by, updated_at
)
SELECT
    h.id,
    COALESCE(NULLIF(d.rubro_code, ''), 'N/A'),
    d.budget_use_id,
    d.obligated_value,
    d.created_by,
    d.created_at,
    d.updated_by,
    d.updated_at
FROM seguimientos.payment_tracking_support_validation_admin_details d
JOIN seguimientos.payment_tracking_support_validation_admin_header h ON h.report_id = d.report_id
WHERE UPPER(COALESCE(h.unit_executor, '')) = 'SPGR'
  AND NOT EXISTS (
    SELECT 1
    FROM seguimientos.payment_tracking_support_validation_spgr_details s
    WHERE s.header_id = h.id
      AND s.bpin_code = COALESCE(NULLIF(d.rubro_code, ''), 'N/A')
      AND COALESCE(s.bpin_description, '') = COALESCE(d.budget_use_id, '')
  );

INSERT INTO seguimientos.payment_tracking_support_validation_ungrd_details (
    header_id, rubro_code, budget_use_id, obligated_value, created_by, created_at, updated_by, updated_at
)
SELECT
    h.id,
    COALESCE(NULLIF(d.rubro_code, ''), 'N/A'),
    d.budget_use_id,
    d.obligated_value,
    d.created_by,
    d.created_at,
    d.updated_by,
    d.updated_at
FROM seguimientos.payment_tracking_support_validation_admin_details d
JOIN seguimientos.payment_tracking_support_validation_admin_header h ON h.report_id = d.report_id
WHERE UPPER(COALESCE(h.unit_executor, '')) <> 'SPGR'
  AND NOT EXISTS (
    SELECT 1
    FROM seguimientos.payment_tracking_support_validation_ungrd_details u
    WHERE u.header_id = h.id
      AND u.rubro_code = COALESCE(NULLIF(d.rubro_code, ''), 'N/A')
      AND COALESCE(u.budget_use_id, '') = COALESCE(d.budget_use_id, '')
  );
