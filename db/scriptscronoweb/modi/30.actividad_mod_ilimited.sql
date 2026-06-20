DROP VIEW modificacion.v_actividadobra;
ALTER TABLE modificacion.actividadobra ALTER COLUMN strdescactividad TYPE character varying;
CREATE OR REPLACE VIEW modificacion.v_actividadobra AS 
 SELECT actividadobra.id,
    actividadobra.boolaiu,
    actividadobra.fechafin,
    actividadobra.fechainicio,
    actividadobra.floatcantidadejecutao,
    actividadobra.floatcantplanifao,
    actividadobra.idcategoria,
    actividadobra.intcodigoobra,
    actividadobra.numvalorejecutao,
    actividadobra.numvalorplanifao,
    actividadobra.oidactiviobra,
    actividadobra.strdescactividad,
    actividadobra.strtipounidadmed,
    actividadobra.tipomodificacion,
    actividadobra.valortotalactividadaiu,
    actividadobra.valorunitario,
    actividadobra.obra_id,
    actividadobra.newfechainicio,
    actividadobra.newfechafin,
    actividadobra.newnumvalorplanifao,
    actividadobra.newfloatcantplanifao,
    actividadobra.newvalorunitario,
    actividadobra.newvalortotalactividadaiu,
    actividadobra.created_at,
    actividadobra.updated_at,
    actividadobra.create_by,
    actividadobra.update_by
   FROM modificacion.actividadobra
  WHERE actividadobra.tipomodificacion::text <> 'D'::text;

ALTER TABLE modificacion.v_actividadobra
  OWNER TO cobra;