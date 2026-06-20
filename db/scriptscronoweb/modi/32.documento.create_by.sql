ALTER TABLE public.documentoobra
  ADD COLUMN create_by character varying;

ALTER TABLE public.documentoobra
  ADD COLUMN update_by character varying;
  
ALTER TABLE public.documentoobra
  ADD COLUMN created_at timestamp without time zone;

ALTER TABLE public.documentoobra
  ADD COLUMN updated_at timestamp without time zone;  