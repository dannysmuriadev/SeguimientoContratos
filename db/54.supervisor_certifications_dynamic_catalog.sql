CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_catalog_supervisor_certifications_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_catalog_supervisor_certifications (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_catalog_supervisor_certifications_id_seq'::regclass),
    item_number integer NOT NULL,
    certification_text text NOT NULL,
    applies_all_contracts boolean NOT NULL DEFAULT true,
    requires_professional_services boolean NOT NULL DEFAULT false,
    payment_phase varchar(10) NOT NULL DEFAULT 'ALL',
    display_order integer NOT NULL DEFAULT 0,
    active boolean NOT NULL DEFAULT true,
    CONSTRAINT payment_tracking_catalog_supervisor_certifications_pkey PRIMARY KEY (id),
    CONSTRAINT uq_payment_tracking_catalog_supervisor_certifications_item_number UNIQUE (item_number),
    CONSTRAINT ck_payment_tracking_catalog_supervisor_certifications_payment_phase CHECK (payment_phase IN ('ALL', 'FIRST', 'LAST'))
);

CREATE INDEX IF NOT EXISTS idx_payment_tracking_catalog_supervisor_certifications_active_order
    ON seguimientos.payment_tracking_catalog_supervisor_certifications (active, display_order, item_number);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_supervisor_certification_items_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_supervisor_certification_items (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_supervisor_certification_items_id_seq'::regclass),
    report_id integer NOT NULL,
    catalog_id integer NOT NULL,
    checked boolean NOT NULL DEFAULT false,
    created_by varchar(100),
    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    updated_by varchar(100),
    updated_at timestamp,
    CONSTRAINT payment_tracking_supervisor_certification_items_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_supervisor_certification_items_report_fk FOREIGN KEY (report_id)
        REFERENCES seguimientos.payment_tracking_reports (id) ON DELETE CASCADE,
    CONSTRAINT payment_tracking_supervisor_certification_items_catalog_fk FOREIGN KEY (catalog_id)
        REFERENCES seguimientos.payment_tracking_catalog_supervisor_certifications (id) ON DELETE CASCADE,
    CONSTRAINT uq_payment_tracking_supervisor_certification_items_report_catalog UNIQUE (report_id, catalog_id)
);

CREATE INDEX IF NOT EXISTS idx_payment_tracking_supervisor_certification_items_report
    ON seguimientos.payment_tracking_supervisor_certification_items (report_id);

INSERT INTO seguimientos.payment_tracking_catalog_supervisor_certifications
    (item_number, certification_text, applies_all_contracts, requires_professional_services, payment_phase, display_order, active)
VALUES
    (1, 'Que se validó y en consecuencia se certifica que el contratista se encuentra al día en los trámites asignados a través del servicio de Gestor de Correspondencia, para el periodo de informe, conforme documento verificado y que fue presentado por el contratista.', true, false, 'ALL', 1, true),
    (2, 'Que se validó y en consecuencia se certifica que el contratista realizó el proceso de inducción de SST, conforme documento verificado y que fue presentado por el contratista.', false, true, 'FIRST', 2, true),
    (3, 'Que se validó y en consecuencia se certifica que el contratista para el último pago presentó el certificado de sin pendientes para contratistas de prestación de servicios profesionales o de apoyo a la gestión FR-1604-CCON-86, conforme documento verificado y que fue presentado por el contratista.', false, true, 'LAST', 3, true),
    (4, 'Que se validó y en consecuencia se certifica que el contratista, para el último pago presentó el Formato Único de Inventario Documental (FUID) FR-1603-CD-02, conforme documento verificado y que fue presentado por el contratista.', false, true, 'LAST', 4, true),
    (5, 'Que se validó y en consecuencia se certifica que el contratista realizó el proceso de rendición de cuentas SST, conforme documento verificado y que fue presentado por el contratista.', false, true, 'LAST', 5, true),
    (6, 'Que se validó y en consecuencia se certifica que, a la fecha, en el marco del contrato no se han presentado multas, incumplimientos, reintegros ni sanciones.', true, false, 'ALL', 6, true),
    (7, 'Que se validó y en consecuencia se certifica que el contratista ha dado cumplimiento a las obligaciones en Seguridad Social, aportes a Fondos de Pensión y aportes a la ARL, así como paz y salvo por conceptos de pagos laborales y fiscales, de acuerdo con la documentación soporte que se anexa.', true, false, 'ALL', 7, true),
    (8, 'Que el contratista, de conformidad con los términos del contrato y las obligaciones que de este se derivan, ha cumplido a satisfacción con las actividades correspondientes al período señalado en el presente documento y en consecuencia con el objeto contractual.', true, false, 'ALL', 8, true)
ON CONFLICT (item_number) DO UPDATE SET
    certification_text = EXCLUDED.certification_text,
    applies_all_contracts = EXCLUDED.applies_all_contracts,
    requires_professional_services = EXCLUDED.requires_professional_services,
    payment_phase = EXCLUDED.payment_phase,
    display_order = EXCLUDED.display_order,
    active = EXCLUDED.active;


INSERT INTO public.tipocontrato
(inttipocontrato, strdesctipocontrato, boolestado, boolestipoconvenio)
VALUES(32, 'Orden de Proveduría', true, false);