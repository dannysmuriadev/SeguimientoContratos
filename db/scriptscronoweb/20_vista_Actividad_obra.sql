drop view if exists modificacion.v_actividadobra;

alter table modificacion.obra add fechaminimafin date; 
ALTER TABLE modificacion.actividadobra
    ALTER COLUMN strdescactividad TYPE character varying(240) COLLATE pg_catalog."default";

CREATE view modificacion.v_actividadobra as select * from modificacion.actividadobra where tipomodificacion!='D';