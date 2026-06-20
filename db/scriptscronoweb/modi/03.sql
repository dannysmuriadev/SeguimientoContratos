/*
ALTER TABLE public.obra
  ADD COLUMN inversion_ejecutada numeric(20,6);
COMMENT ON COLUMN public.obra.inversion_ejecutada IS 'Inversión Ejecutada';

ALTER TABLE public.obra
  ADD COLUMN por_avance_obra_energia numeric(20,6);
COMMENT ON COLUMN public.obra.por_avance_obra_energia IS 'Porcentaje Avance Obra Energía';
*/
ALTER TABLE public.obra
  ADD COLUMN proyecto_contrato boolean not null default false;
COMMENT ON COLUMN public.obra.proyecto_contrato IS 'Indica si la obra corresponde a la programación de un contrato';

ALTER TABLE public.contrato
  ADD COLUMN obra_contrato integer;
COMMENT ON COLUMN public.contrato.obra_contrato IS 'Obra asociada al contrato para gestionar la programación del mismo';
ALTER TABLE public.contrato
  ADD FOREIGN KEY (obra_contrato) REFERENCES public.obra (intcodigoobra) ON UPDATE NO ACTION ON DELETE NO ACTION;

