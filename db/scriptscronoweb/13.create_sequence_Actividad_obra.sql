/**
CREATE SEQUENCE public.seq_actividad_obra_new
  INCREMENT 1
  MINVALUE 6000
  MAXVALUE 600000
  START 6004
  CACHE 1;
ALTER TABLE public.seq_actividad_obra_new
  OWNER TO cobra;
**/


CREATE SEQUENCE public.seq_actividad_obra_periodo_new
  INCREMENT 1
  MINVALUE 60000
  MAXVALUE 600000
  START 60000
  CACHE 1;
ALTER TABLE public.seq_actividad_obra_periodo_new
  OWNER TO cobra;

  
