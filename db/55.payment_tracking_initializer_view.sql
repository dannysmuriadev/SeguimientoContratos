CREATE OR REPLACE VIEW seguimientos.v_payment_tracking_initializer_context AS
SELECT
    a.intidcontrato,
    b.inttipocontrato,
    b.strdesctipocontrato,
    t.int_tipo_persona_juridica,
    t.intcodigo,a.intidsupervisor
FROM contrato a,
     tipocontrato b,
     contratocontratista c,
     autenticacion.tercero t
WHERE a.inttipocontrato = b.inttipocontrato
  AND a.intidcontrato = c.intidcontrato
  AND c.intcodigo = t.intcodigo;