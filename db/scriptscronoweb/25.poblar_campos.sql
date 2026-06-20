UPDATE "public"."actividadobra"
SET valorunitario=numvalorplanifao WHERE valorunitario IS NULL;

UPDATE "public"."actividadobra"
SET valorunitario=numvalorplanifao WHERE valorunitario=0;

UPDATE "public"."actividadobra"
SET valortotalactividadaiu=numvalorplanifao*floatcantplanifao WHERE valortotalactividadaiu IS NULL;

UPDATE "public"."actividadobra"
SET valortotalactividadaiu=numvalorplanifao*floatcantplanifao WHERE valortotalactividadaiu=0;

UPDATE "public"."obra" SET costo_directo= numvaltotobra/((1+((floatporadmon+floatporimprevi+floatporotros+floatporutilidad*(1+(floatporivasobreutil/100)))/100)))
WHERE boolincluyeaiu=False;
	
UPDATE "public"."obra" SET costo_directo = numvaltotobra WHERE boolincluyeaiu=True;