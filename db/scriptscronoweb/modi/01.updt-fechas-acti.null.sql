update public.actividadobra set fechainicio=sub.datefeciniobra from (
select actividadobra.oidactiviobra, obra.datefeciniobra, obra.datefecfinobra from public.actividadobra join obra on obra.intcodigoobra = actividadobra.intcodigoobra
) as sub where actividadobra.oidactiviobra = sub.oidactiviobra and actividadobra.fechainicio is null;

update public.actividadobra set fechafin=sub.datefecfinobra from (
select actividadobra.oidactiviobra, obra.datefeciniobra, obra.datefecfinobra from public.actividadobra join obra on obra.intcodigoobra = actividadobra.intcodigoobra
) as sub where actividadobra.oidactiviobra = sub.oidactiviobra and actividadobra.fechafin is null;