CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_catalog_item_kits_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_catalog_item_kits (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_catalog_item_kits_id_seq'::regclass),
    name varchar(150) NOT NULL,
    display_order integer NOT NULL DEFAULT 0,
    active boolean NOT NULL DEFAULT true,
    CONSTRAINT payment_tracking_catalog_item_kits_pkey PRIMARY KEY (id),
    CONSTRAINT uq_payment_tracking_catalog_item_kits_name UNIQUE (name)
);
CREATE INDEX IF NOT EXISTS idx_payment_tracking_catalog_item_kits_active_order
    ON seguimientos.payment_tracking_catalog_item_kits (active, display_order, name);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_catalog_departments_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_catalog_departments (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_catalog_departments_id_seq'::regclass),
    name varchar(150) NOT NULL,
    display_order integer NOT NULL DEFAULT 0,
    active boolean NOT NULL DEFAULT true,
    CONSTRAINT payment_tracking_catalog_departments_pkey PRIMARY KEY (id),
    CONSTRAINT uq_payment_tracking_catalog_departments_name UNIQUE (name)
);
CREATE INDEX IF NOT EXISTS idx_payment_tracking_catalog_departments_active_order
    ON seguimientos.payment_tracking_catalog_departments (active, display_order, name);

CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_catalog_municipalities_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_catalog_municipalities (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_catalog_municipalities_id_seq'::regclass),
    department_id integer NOT NULL,
    name varchar(150) NOT NULL,
    display_order integer NOT NULL DEFAULT 0,
    active boolean NOT NULL DEFAULT true,
    CONSTRAINT payment_tracking_catalog_municipalities_pkey PRIMARY KEY (id),
    CONSTRAINT payment_tracking_catalog_municipalities_department_fk FOREIGN KEY (department_id)
        REFERENCES seguimientos.payment_tracking_catalog_departments (id) ON DELETE CASCADE,
    CONSTRAINT uq_payment_tracking_catalog_municipalities_department_name UNIQUE (department_id, name)
);
CREATE INDEX IF NOT EXISTS idx_payment_tracking_catalog_municipalities_department_active_order
    ON seguimientos.payment_tracking_catalog_municipalities (department_id, active, display_order, name);

INSERT INTO seguimientos.payment_tracking_catalog_item_kits (name, display_order, active) VALUES
    ('Kit Alimentario', 1, true),
    ('Kit de Aseo', 2, true),
    ('Kit de Cocina', 3, true),
    ('Hamacas', 4, true),
    ('Sábanas', 5, true),
    ('Toldillos', 6, true),
    ('Tejas de Zinc', 7, true),
    ('Tanques de Agua', 8, true)
ON CONFLICT (name) DO UPDATE SET
    display_order = EXCLUDED.display_order,
    active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_departments (name, display_order, active) VALUES
    ('Putumayo', 1, true),
    ('Antioquia', 2, true),
    ('Cundinamarca', 3, true),
    ('Valle del Cauca', 4, true),
    ('Atlántico', 5, true),
    ('Bolívar', 6, true),
    ('Meta', 7, true),
    ('Nariño', 8, true)
ON CONFLICT (name) DO UPDATE SET
    display_order = EXCLUDED.display_order,
    active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_municipalities (department_id, name, display_order, active)
SELECT d.id, x.name, x.display_order, true
FROM seguimientos.payment_tracking_catalog_departments d
JOIN (
    VALUES
        ('Putumayo', 'Mocoa', 1),
        ('Putumayo', 'Villagarzón', 2),
        ('Putumayo', 'Puerto Asís', 3),
        ('Putumayo', 'Orito', 4),
        ('Putumayo', 'Sibundoy', 5),
        ('Antioquia', 'Medellín', 1),
        ('Antioquia', 'Bello', 2),
        ('Antioquia', 'Envigado', 3),
        ('Antioquia', 'Itagüí', 4),
        ('Antioquia', 'Apartadó', 5),
        ('Cundinamarca', 'Bogotá', 1),
        ('Cundinamarca', 'Soacha', 2),
        ('Cundinamarca', 'Chía', 3),
        ('Cundinamarca', 'Zipaquirá', 4),
        ('Cundinamarca', 'Girardot', 5),
        ('Valle del Cauca', 'Cali', 1),
        ('Valle del Cauca', 'Buenaventura', 2),
        ('Valle del Cauca', 'Palmira', 3),
        ('Valle del Cauca', 'Buga', 4),
        ('Atlántico', 'Barranquilla', 1),
        ('Atlántico', 'Soledad', 2),
        ('Atlántico', 'Malambo', 3),
        ('Atlántico', 'Sabanalarga', 4),
        ('Bolívar', 'Cartagena', 1),
        ('Bolívar', 'Magangué', 2),
        ('Bolívar', 'Turbaco', 3),
        ('Meta', 'Villavicencio', 1),
        ('Meta', 'Acacías', 2),
        ('Meta', 'Granada', 3),
        ('Nariño', 'Pasto', 1),
        ('Nariño', 'Tumaco', 2),
        ('Nariño', 'Ipiales', 3)
) AS x(department_name, name, display_order)
    ON x.department_name = d.name
ON CONFLICT (department_id, name) DO UPDATE SET
    display_order = EXCLUDED.display_order,
    active = EXCLUDED.active;
