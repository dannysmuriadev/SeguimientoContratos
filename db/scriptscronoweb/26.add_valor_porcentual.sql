alter table obra add boolvalorporcentual boolean;
alter table actividadobra add porcsobreconvenio numeric(20,6);
CREATE OR REPLACE VIEW public.v_actividadobra
    AS
     SELECT a.oidactiviobra,
    a.strdescactividad,
    b.nombre AS categoria,
    a.idcategoria,
    a.strtipounidadmed,
    a.floatcantplanifao,
    a.fechainicio,
    a.fechafin,
    a.intcodigoobra,
    a.valorunitario,
    a.numvalorplanifao,
    a.valortotalactividadaiu,
    a.floatcantidadejecutao,
    a.porcentajeavance,
	a.porcsobreconvenio
   FROM actividadobra a,
    categoria b
  WHERE a.idcategoria = b.id;