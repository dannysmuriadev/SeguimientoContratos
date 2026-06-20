-- Schema: pae

-- DROP SCHEMA pae;

CREATE SCHEMA pae
  AUTHORIZATION cobra;


-- Table: pae.pae

-- DROP TABLE pae.pae;

CREATE TABLE pae.pae
(
  id serial NOT NULL,
  strnombrepae character varying(1000),
  valpresupuesto numeric(26,2),
  valejecutado numeric(26,2),
  poravnfisico numeric(26,2),
  CONSTRAINT pk_id PRIMARY KEY (id)
)
WITH (
  OIDS=FALSE
);
ALTER TABLE pae.pae
  OWNER TO cobra;
-- Table: pae.tablaactividadespae

-- DROP TABLE pae.tablaactividadespae;

CREATE TABLE pae.tablaactividadespae
(
  id serial NOT NULL,
  paeid integer,
  objetivoid integer,
  codlocalizacion integer,
  valpresupuestoact numeric(26,2),
  poravancefisicoact numeric(26,2),
  valejecutadoact numeric(26,2),
  strdescripcionact character varying(1000),
  dateinicioact date,
  datefinact date,
  idrelacionresponsables integer,
  idrelapoyo integer,
  CONSTRAINT pk_idactividades PRIMARY KEY (id)
)
WITH (
  OIDS=FALSE
);
ALTER TABLE pae.tablaactividadespae
  OWNER TO cobra;
-- Table: pae.tablafasespae

-- DROP TABLE pae.tablafasespae;

CREATE TABLE pae.tablafasespae
(
  id serial NOT NULL,
  strnombrefase character varying(1000),
  CONSTRAINT pk_idfase PRIMARY KEY (id)
)
WITH (
  OIDS=FALSE
);
ALTER TABLE pae.tablafasespae
  OWNER TO cobra;
-- Table: pae.tablaobjetivospae

-- DROP TABLE pae.tablaobjetivospae;

CREATE TABLE pae.tablaobjetivospae
(
  id serial NOT NULL,
  strnombreobjetivo character varying(1000),
  paeid integer,
  faseid integer,
  sectorid integer,
  CONSTRAINT pk_idobjetivo PRIMARY KEY (id)
)
WITH (
  OIDS=FALSE
);
ALTER TABLE pae.tablaobjetivospae
  OWNER TO cobra;
-- Table: pae.tablasectorespae

-- DROP TABLE pae.tablasectorespae;

CREATE TABLE pae.tablasectorespae
(
  strnombresector character varying(1000),
  id serial NOT NULL,
  CONSTRAINT "pk_idSectores" PRIMARY KEY (id)
)
WITH (
  OIDS=FALSE
);
ALTER TABLE pae.tablasectorespae
  OWNER TO cobra;

INSERT INTO pae.pae(
            id, strnombrepae, valpresupuesto, valejecutado, poravnfisico)
    VALUES (1,'PAE PRUEBA I',5652.25,65689.58,8568.55);
INSERT INTO pae.pae(
            id, strnombrepae, valpresupuesto, valejecutado, poravnfisico)
    VALUES (2,'PAE PRUEBA II',4442.25,44.25,4853.25);
    INSERT INTO pae.pae(
            id, strnombrepae, valpresupuesto, valejecutado, poravnfisico)
    VALUES (3,'PAE PRUEBA III',8565.25,96.25,863.25);
    INSERT INTO pae.pae(
            id, strnombrepae, valpresupuesto, valejecutado, poravnfisico)
    VALUES (4,'PRUEBA IV',2565.25,9855.25,953.25);

INSERT INTO pae.tablaactividadespae(
            id, paeid, objetivoid, codlocalizacion, valpresupuestoact, poravancefisicoact, 
            valejecutadoact, strdescripcionact, dateinicioact, datefinact, 
            idrelacionresponsables, idrelapoyo)
    VALUES (4,2,1,1,12323.00,23423.00,423423.00,'423423DASD ','2021-03-01','2021-03-02',1,1);
INSERT INTO pae.tablaactividadespae(
            id, paeid, objetivoid, codlocalizacion, valpresupuestoact, poravancefisicoact, 
            valejecutadoact, strdescripcionact, dateinicioact, datefinact, 
            idrelacionresponsables, idrelapoyo)
    VALUES (5,2,3,1,765.00,9857.00,567567.00,'SEGUNDA PRUEBA','2021-03-05','2021-05-02',1,1
);
INSERT INTO pae.tablaactividadespae(
            id, paeid, objetivoid, codlocalizacion, valpresupuestoact, poravancefisicoact, 
            valejecutadoact, strdescripcionact, dateinicioact, datefinact, 
            idrelacionresponsables, idrelapoyo)
    VALUES (6,2,2,3,343.00,35345.00,34534.00,'53453 DFSDF','2021-01-01','2021-01-05',1,1
);
INSERT INTO pae.tablaactividadespae(
            id, paeid, objetivoid, codlocalizacion, valpresupuestoact, poravancefisicoact, 
            valejecutadoact, strdescripcionact, dateinicioact, datefinact, 
            idrelacionresponsables, idrelapoyo)
    VALUES (7,1,1,3,343.00,35345.00,343534.00,'534253 DFSDF','2021-01-01','2021-01-05',1,1
);
INSERT INTO pae.tablafasespae(
            id, strnombrefase)
    VALUES (1,'PRUEBA FASE');

INSERT INTO pae.tablaobjetivospae(
            id, strnombreobjetivo, paeid, faseid, sectorid)
    VALUES (1,'PRUEBA OBJETIVO ',1,1,1);
    INSERT INTO pae.tablaobjetivospae(
            id, strnombreobjetivo, paeid, faseid, sectorid)
    VALUES (2,'PRUEBA OBJETIVO II',2,1,1);

INSERT INTO pae.tablaobjetivospae(
            id, strnombreobjetivo, paeid, faseid, sectorid)
    VALUES (3,'PRUEBA OBJETIVO III',2,1,1);


INSERT INTO pae.tablasectorespae(
            strnombresector, id)
    VALUES ('PREUBA SECTOR',1);

