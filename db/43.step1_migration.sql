-- Migration script for Step 1 (Tracking) modifications

-- Add new columns to the Tracking Step table
ALTER TABLE seguimientos.payment_tracking_step_tracking
ADD COLUMN modifica_declaracion_retencion boolean,
ADD COLUMN numero_factura varchar(255),
ADD COLUMN fecha_factura date,
ADD COLUMN valor_iva numeric,
ADD COLUMN tiene_retegarantia boolean,
ADD COLUMN valor_retegarantia numeric,
ADD COLUMN porcentaje_retegarantia numeric,
ADD COLUMN numero_ratificacion varchar(255);

-- Create sequence for the execution locations details
CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_execution_locations_id_seq START WITH 1 INCREMENT BY 1;

-- Create the master-detail table for execution locations
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_execution_locations (
    id integer PRIMARY KEY,
    tracking_id integer NOT NULL,
    departamento varchar(255),
    municipio varchar(255),
    porcentaje_inversion numeric,
    CONSTRAINT fk_execution_locations_tracking FOREIGN KEY (tracking_id) REFERENCES seguimientos.payment_tracking_step_tracking(id) ON DELETE CASCADE
);

-- Associate sequence with column implicitly 
ALTER SEQUENCE seguimientos.payment_tracking_execution_locations_id_seq OWNED BY seguimientos.payment_tracking_execution_locations.id;
ALTER TABLE seguimientos.payment_tracking_execution_locations ALTER COLUMN id SET DEFAULT nextval('seguimientos.payment_tracking_execution_locations_id_seq');
