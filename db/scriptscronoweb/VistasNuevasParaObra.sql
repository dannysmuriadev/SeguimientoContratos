
create view ubicacionobra as select a.intidserial,a.intcodigoobra,b.strpais,b.strdepartamento,b.strmunicipio,b.floatlatitud,b.floatlongitud 
from public.obralocalidad a 
join chsolicitudes.localidad b on a.strcodigolocalidad=b.strcodigolocalidad order by a.intidserial DESC;

ALTER TABLE public.ubicacionobra
    OWNER TO cobra;
-- View: public.viewobrarelacion

-- DROP VIEW public.viewobrarelacion;

CREATE OR REPLACE VIEW public.viewobrarelacion
 AS
 SELECT obra.intcodigoobra,
    relaciontiposubtipoobra.tipoproyecto AS intipoproyecto,
    tipoproyecto.strnombre AS tipo_proyecto,
    upper(tipoestadobra.strdesctipoestado::text) AS estado_obra,
    upper(lineanegocio.strdesclineanegocio::text) AS linea_negocio
   FROM obra
     JOIN relaciontiposubtipoobra ON obra.inttipoobra = relaciontiposubtipoobra.tipoobra
     JOIN tipoproyecto ON relaciontiposubtipoobra.tipoproyecto = tipoproyecto.intidtipoproyecto
     JOIN tipoestadobra ON tipoestadobra.intestadoobra = obra.intestadoobra
     JOIN lineanegocio ON lineanegocio.intlineanegocio = obra.lineanegocio;

ALTER TABLE public.viewobrarelacion
    OWNER TO cobra;
