alter table modificacion.obra add newnumvaltotobra numeric(20,6);

CREATE SEQUENCE public.hibernate_sequence
    START WITH 100060
    INCREMENT BY 1
    MINVALUE 100000
    MAXVALUE 9999999999999999
    CACHE 20;
