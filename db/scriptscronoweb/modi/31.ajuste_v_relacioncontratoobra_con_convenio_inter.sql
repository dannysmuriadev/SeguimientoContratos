-- View: modificacion.v_relacioncontratoobra

-- DROP VIEW modificacion.v_relacioncontratoobra;

CREATE OR REPLACE VIEW modificacion.v_relacioncontratoobra AS 
 SELECT o.intcodigoobra AS id,
    o.intcodigoobra,
    cto.intidcontrato
   FROM obra o
     LEFT JOIN ( SELECT rco.intcodigoobra,
            min(rco.intidcontrato) AS intidcontrato
           FROM relacioncontratoobra rco
             JOIN contrato pc ON rco.intidcontrato = pc.intidcontrato
          WHERE pc.inttipocontrato IS NOT NULL
          GROUP BY rco.intcodigoobra) cto ON o.intcodigoobra = cto.intcodigoobra;

ALTER TABLE modificacion.v_relacioncontratoobra
  OWNER TO cobra;
