

--Update de las fechas de incio y fin de actividades actuales:
UPDATE "public"."actividadobra"
		SET fechainicio = SUBQUERY.act_fechainicio, fechafin = SUBQUERY.act_fechafin FROM
		(SELECT  f.id_act as act_id,
                  f.id_obra as obra_id,
                  f.fechainicio as act_fechainicio,
                  g.fechafin as act_fechafin
          FROM 
        (SELECT	r.oidactiviobra as id_act,
		p.intcodigoobra as id_obra,
		MIN(p.datefeciniperiodo) as fechainicio
          FROM "public"."relacionactividadobraperiodo" r 
		  LEFT JOIN "public"."periodo" p
          ON r.intidperiodo=p.intidperiodo WHERE r.floatcantplanif>0   
          GROUP BY r.oidactiviobra, p.intcodigoobra) f
          LEFT JOIN
          (SELECT r.oidactiviobra as id_act, p.intcodigoobra as id_obra, MAX(p.datefecfinperiodo) as fechafin
          FROM "public"."relacionactividadobraperiodo" r LEFT JOIN "public"."periodo" p
          ON r.intidperiodo=p.intidperiodo WHERE r.floatcantplanif>0 
          GROUP BY r.oidactiviobra, p.intcodigoobra) g
          ON f.id_act=g.id_act) AS SUBQUERY 
        WHERE actividadobra.oidactiviobra=SUBQUERY.act_id;



--Actualización de datos en campos nuevos (Obras en ejecución)

UPDATE "public"."actividadobra"
SET valorunitario=numvalorplanifao WHERE valorunitario IS NULL;

UPDATE "public"."actividadobra"
SET valorunitario=numvalorplanifao WHERE valorunitario=0;

UPDATE "public"."actividadobra"
SET valortotalactividadaiu=numvalorplanifao*floatcantplanifao WHERE valortotalactividadaiu IS NULL;

UPDATE "public"."actividadobra"
SET valortotalactividadaiu=numvalorplanifao*floatcantplanifao WHERE valortotalactividadaiu=0;


