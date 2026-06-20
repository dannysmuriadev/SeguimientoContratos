CREATE SEQUENCE IF NOT EXISTS seguimientos.payment_tracking_catalog_spgr_bpins_id_seq;
CREATE TABLE IF NOT EXISTS seguimientos.payment_tracking_catalog_spgr_bpins (
    id integer NOT NULL DEFAULT nextval('seguimientos.payment_tracking_catalog_spgr_bpins_id_seq'::regclass),
    code varchar(80) NOT NULL,
    description text NOT NULL,
    display_order integer NOT NULL DEFAULT 0,
    active boolean NOT NULL DEFAULT true,
    CONSTRAINT payment_tracking_catalog_spgr_bpins_pkey PRIMARY KEY (id),
    CONSTRAINT uq_payment_tracking_catalog_spgr_bpins_code UNIQUE (code)
);

CREATE INDEX IF NOT EXISTS idx_payment_tracking_catalog_spgr_bpins_active_order
    ON seguimientos.payment_tracking_catalog_spgr_bpins (active, display_order, code);

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2026-1001-2019-8601-0001', 'CONSTRUCCION DE OBRAS DE REDUCCION Y MITIGACION DEL RIESGO EN EL CASCO DEL PLAN DE ACCION ESPECIFICO PARA LA RECONSTRUCCION DEL MUNICIPIO DE MOCOA DEL DEPARTAMENTO DEL PUTUMAYO.', 1, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2019-0604-2019-8601-0078', 'REHABILITACION DE LOS 2 PUENTES PEATONALES POLA Y CANGUA EN EL MUNICIPIO DE BARRANCABERMEJA SANTANDER.', 2, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2027-1001-2019-6201-0035', 'ELABORACION DE ESTUDIOS DETALLADOS DE RIESGO POR LAHARES EN LA MICROCUENCA DEL RIO PASTO ENTRE EL HOSPITAL INFANTIL Y SECTOR CANCERLOGICO DEL MUNICIPIO DE PASTO.', 3, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2027-1001-2019-6201-0034', 'ELABORACION E ESTUDIOS DE AMENAZA VULNERABILIDAD Y RIESGOS POR REMOCION EN MASA INUNDACIONES Y AVENIDAS TORRENCIALES EN EL MUNICIPIO DE MOCOA.', 4, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0602-2019-8601-0036', 'CONSTRUCCION DE VIAS RURALES MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN EL BARRIO JARDINES DE BALBOA CRA 28 ENTRE CALLE 7A DEL MUNICIPIO DE AGUADAS DEPARTAMENTO DEL PUTUMAYO.', 5, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0017', 'MEJORAMIENTO DE LA VIA URBANA MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN LA CR 14 URB CAMARON ENTE CL 11 Y QUEBRADA LOS PINOS Y CL 12 DEL MUNICIPIO DE MOCOA.', 6, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0019', 'MEJORAMIENTO DE LA VIA URBANA MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN EL BARRIO VILLA DANIELA DEL MUNICIPIO DE MOCOA.', 7, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-1203-2019-8601-0041', 'CENTRO DE INDICADORES MEDIANTE LA OPTIMIZACION Y AMPLIACION DE LA PLANTA DE ALCANTARILLADO SANITARIO DESDE LA CRA 9 CON LA PROYECCION DE LA CL 24 COMPRENDIDA POR LOS BARRIOS BAJO CAVANERA Y PRADO NORTE DEL MUNICIPIO DE MOCOA.', 8, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2013-1203-2019-8601-0037', 'CENTRO DE INDICADORES MEDIANTE LA CARACTERIZACION EN TUBERIA DE 3 PULGADAS LLAVES Y SANITARIOS EN EL BARRIO EL CARMEN MUNICIPIO DE MOCOA DEPARTAMENTO DEL PUTUMAYO.', 9, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGL-2021-0604-2011-8601-0002', 'MEJORAMIENTO DE LA MALLA VIAL DEL MUNICIPIO DE MOCOA MEDIANTE PAVIMENTO EN CONCRETO RIGIDO EN EL ANILLO VIAL MICROCUENCA LA CULEBRA.', 10, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0026', 'MEJORAMIENTO DE VIAS URBANAS MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO URBANIZACION VILLA CAMARON CALLE 15 Y SECTOR JUNTA PARROQUIAL ENTRE CARRERAS 13 Y 17 DEL MUNICIPIO DE MOCOA.', 11, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0040', 'MEJORAMIENTO DE LA VIA URBANA MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN EL BARRIO EL DORADO DEL MUNICIPIO DE MOCOA.', 12, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0602-2019-8601-0040', 'PAVIMENTACION DE VIAS AFECTADAS POR LLUVIAS TORRENCIALES MEDIANTE PAVIMENTACION MUNICIPIO DE SAN MIGUEL DE AGREDA DEPARTAMENTO DEL PUTUMAYO.', 13, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0021', 'MEJORAMIENTO DE LA VIA URBANA MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN BARRIO PIYAYO DEL MUNICIPIO DE MOCOA.', 14, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0025', 'MEJORAMIENTO DE LA VIA URBANA MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN EL BARRIO PEONION ENTE QUEBRADA LAS PALMAS DEL MUNICIPIO DE MOCOA.', 15, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2402-0604-2019-8601-0036', 'MEJORAMIENTO DE PAVIMENTO RIGIDO EN DIFERENTES TRAMOS DEL BARRIO VILLA DANIELA EN EL MUNICIPIO DE MOCOA DEPARTAMENTO DEL PUTUMAYO.', 16, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0039', 'MEJORAMIENTO DE VIA URBANA MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN EL BARRIO CONDOMINO NORTE DEL MUNICIPIO DE MOCOA.', 17, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2026-1006-2019-8601-0019', 'CONSTRUCCION Y REHABILITACION DE OBRAS DE PROTECCION EN LA MARGEN DERECHA DEL RIO GUINEO EN EL MUNICIPIO DE SAN JOSE DEL GUAVIARE.', 18, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0031', 'MEJORAMIENTO DE LA VIA URBANA MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN EL BARRIO CHAPARRA DEL MUNICIPIO DE MOCOA.', 19, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2027-1001-2019-1801-0096', 'DESARROLLO DE OBRAS DE MITIGACION DEL RIESGO DE LA QUEBRADA LA SABANA MEDIANTE LA CONSTRUCCION DE MUROS DE CONTENCION EN LA VIA CALLE 12A BARRIO GILBERTO DE ALZATE MUNICIPIO DE FLORENCIA.', 20, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('04AD-2402-0604-2019-8601-0027', 'MEJORAMIENTO DE VIA URBANA MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN LA CR 6A ENTRE CL 10 HOMERO Y CL 7 SUR DEL MUNICIPIO DE MOCOA.', 21, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0028', 'MEJORAMIENTO DE VIAS URBANAS MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN VIA CIUDADANA DEPORTIVA ENTRE CALLE 12 Y CARRERA 2 DEL MUNICIPIO DE MOCOA.', 22, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0033', 'MEJORAMIENTO DE VIAS URBANAS MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN EL BARRIO QUINTA PAREDES DEL MUNICIPIO DE MOCOA.', 23, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2025-1001-2019-1852-0079', 'CONSTRUCCION DRENAJE DE PLAYON HIDRAULICA EN LA QUEBRADA LAS GAVIOTAS CASCO URBANO MUNICIPIO DE PUERTO RICO DEPARTAMENTO DEL CAQUETA.', 24, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2025-1001-2019-1827-0033', 'AMPLIACION MEJORA DE OBRA DE ADECUACION HIDRAULICA EN LA QUEBRADA CASA YATACO GENERANDO INICIO DE EL CANAL DEPARTAMENTAL EN EL MUNICIPIO DE OROZCO DE DEPARTAMENTO DEL CAUCA.', 25, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('04AR-3206-1001-2028-0006-0010', 'CONSTRUCCION DE OBRAS DE ADECUACION HIDRAULICA Y RECUPERACION DE LAS ORILLAS DE LA QUEBRADA LAS DAMAS Y EL RIO GUAYAS EN EL MUNICIPIO DEPARTAMENTO DEL CAQUETA.', 26, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0018', 'MEJORAMIENTO DE VIAS URBANAS MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN CL 29 ENTRE AV PITALITO Y VARIANTE SAN FRANCISCO DEL MUNICIPIO DE MOCOA.', 27, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2023-0904-2019-8601-0009', 'ESTABILIZACION DE LADERAS DEL BARRIO CION DEL MOTOYA PAPA VENTAJAL DE MOCOA HACIA DE LOS RIOS MULATO Y SANGOYACO DEL MUNICIPIO DE MOCOA.', 28, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0601-2019-8601-0042', 'MEJORAMIENTO DE LA VIA URBANA MEDIANTE LA PAVIMENTACION Y CONCRETO HIDRAULICO EN LA URBANIZACION QUINTAS DE LA LOMA DEL MUNICIPIO DE MOCOA.', 29, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-4503-1000-2029-6419-0017', 'REESTABLECIMIENTO DE LA MARGEN IZQUIERDA DEL RIO GUAYABETO DESDE LOS KILOMETROS DE GATAROVE VIEJO Y BARRIOS DE CIUDAD BOLIVAR.', 30, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-3207-0900-2019-1301-0293', 'CONSTRUCCION DE OBRAS DE PREVENCION Y MITIGACION DE LA EROSION COSTERA EN EL SECTOR DEL CARRERO EN LA CIUDAD DE CARTAGENA DE INDIAS.', 31, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-3206-0900-2020-8601-0196', 'REHABILITACION DE TALUD MEDIANTE OBRAS DE ESTABILIZACION EN LA MARGEN DERECHA DE LA VIA NACIONAL DEL CARARE EN EL SENTIDO VELEZ - BUCARAMANGA.', 32, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2022-0602-2019-8601-1013', 'CONSTRUCCION DE PAVIMENTO VEHICULAR EN CONCRETO DE ALTO DESEMPEÑO EN EL SECTOR DEL PUTUMAYO.', 33, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0028', 'MEJORAMIENTO DE LA VIA URBANA MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN CALLE 11 ENTRE CARRERA 14 Y CARRERA 18 BARRIO PRIMERO DE MAYO EN EL MUNICIPIO DE MOCOA.', 34, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0016', 'MEJORAMIENTO DE VIA URBANA MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN EL BARRIO CERROMEN APITA EN EL MUNICIPIO DE MOCOA.', 35, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0022', 'MEJORAMIENTO DE VIAS URBANAS MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO CALLE 1A SUR ENTRE CEMENTERIO Y CRA 8 VIA PASTO EN EL MUNICIPIO DE MOCOA.', 36, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0029', 'MEJORAMIENTO DE MALLA VIAL MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN LOS BARRIOS JARDINES DE BALBOA Y LA UNION DEL MUNICIPIO DE MOCOA.', 37, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-0604-2019-8601-0032', 'MEJORAMIENTO DE LA VIA URBANA MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN CR 12B ENTRE CL 13 SUR y CL 6 SUR BARRIO SAN ANDRES DEL MUNICIPIO DE MOCOA.', 38, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2026-0904-2019-8601-0034', 'MEJORAMIENTO DE LA VIA URBANA MEDIANTE LA PAVIMENTACION EN CONCRETO HIDRAULICO EN LA CR 7 ENTRE CL 1 Y CL 5 BARRIO VENEGAS DEL MUNICIPIO DE MOCOA.', 39, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;

INSERT INTO seguimientos.payment_tracking_catalog_spgr_bpins (code, description, display_order, active) 
VALUES ('DGA-2024-02-02-001-002-42000', 'MEJORAMIENTO DE ACUEDUCTO RURAL DEL CENTRO POBLADO DE LIRIOS Y ORATORIO MEDIANTE OBRAS COMPLEMENTARIAS.', 40, true)
ON CONFLICT (code) DO UPDATE SET description = EXCLUDED.description, display_order = EXCLUDED.display_order, active = EXCLUDED.active;