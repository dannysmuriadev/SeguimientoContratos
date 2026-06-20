-- Alarma evento 31 para Payment Tracking (supervisor)
-- Funcion normalizada para estrategia Java: f_alarma_34
-- Crea/actualiza plantilla y funcion que inserta correos en envio_correo

INSERT INTO alarmas.alarma_plantilla (idevento, plantillahtml, asunto_correo, estado)
VALUES (
    31,
    '<html xmlns="http://www.w3.org/1999/xhtml">
<head>
  <meta name="viewport" content="width=device-width" />
  <meta http-equiv="Content-Type" content="text/html; charset=utf8" />
  <title>NOTIFICACIÓN AL SUPERVISOR</title>
</head>
<body style="background-color:#e2eefa;font-family:Arial,Helvetica,sans-serif;margin:0;padding:0;">
  <table width="100%" cellpadding="0" cellspacing="0" style="background-color:#e2eefa;padding:16px 0;">
    <tr>
      <td align="center">
        <table width="620" cellpadding="0" cellspacing="0" style="background:#ffffff;border-collapse:collapse;">
          <tr>
            <td style="background:#044587;padding:14px 18px;">
              <table width="100%" cellpadding="0" cellspacing="0">
                <tr>
                  <td align="left">
                    <img src="[LOGO]" alt="Logo" style="max-height:56px;border:0;" />
                  </td>
                  <td align="right" style="color:#ffffff;font-size:12px;">
                    Asistencia tecnica:<br/>soportesiente@interkont.co
                  </td>
                </tr>
              </table>
            </td>
          </tr>
          <tr>
            <td style="padding:24px;color:#111827;">
              <h3 style="margin:0 0 12px 0;color:#044587;">NOTIFICACIÓN AL SUPERVISOR</h3>
              <p style="font-size:14px;line-height:1.6;margin:0;">
                Hola [NombreUsuario],
              </p>
              <p style="font-size:14px;line-height:1.6;margin:8px 0 0 0;">
                Usted tiene un seguimiento que amerita de su atención:
                <strong>[numero]</strong> que fue creado el dia <strong>[fecha_creacion]</strong>
                y modificado el <strong>[fecha_modificacion]</strong>.
              </p>
              <div style="margin-top:18px;">
                <a href="[URL]" style="display:inline-block;background:#00953a;color:#ffffff;text-decoration:none;padding:10px 16px;border-radius:4px;">
                  Ir a Siente
                </a>
              </div>
            </td>
          </tr>
          <tr>
            <td style="background:#044587;padding:12px 18px;">
              <table width="100%" cellpadding="0" cellspacing="0">
                <tr>
                  <td style="color:#b9d1ea;font-size:12px;" width="65%">
                    Con Siente usted podra crear, gestionar o consultar cualquier proyecto ejecutado por UNGRD.
                  </td>
                  <td align="right" width="35%">
                    <img src="[LOGO2]" alt="Logo footer" style="max-height:70px;border:0;" />
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
</body>
</html>',
    'NOTIFICACIÓN AL SUPERVISOR',
    true
);

-- DROP FUNCTION IF EXISTS alarmas.f_alarma_34(integer);
CREATE OR REPLACE FUNCTION alarmas.f_alarma_34(p_contrato_id integer)
RETURNS boolean
LANGUAGE plpgsql
AS $function$
DECLARE
    vPlantillaHTML TEXT;
    vHtml TEXT;
    vLogo varchar;
    vLogoFooter varchar;
    vAsunto varchar := 'NOTIFICACIÓN AL SUPERVISOR';
    vEmailEnvio varchar;
    vUrl varchar;

    vReport RECORD;
    vDestinatario RECORD;
BEGIN
    SELECT strvalorparametro
    INTO vLogo
    FROM configuracion.configuracion_siente
    WHERE strcodigoparametro = 'logo_correo';

    SELECT strvalorparametro
    INTO vLogoFooter
    FROM configuracion.configuracion_siente
    WHERE strcodigoparametro = 'logo_footer_correo';

    SELECT strvalorparametro
    INTO vEmailEnvio
    FROM configuracion.configuracion_siente
    WHERE strcodigoparametro = 'correoInformacion';

    SELECT strvalorparametro
    INTO vUrl
    FROM configuracion.configuracion_siente
    WHERE strcodigoparametro = 'direccionIPContexto';

    vUrl := COALESCE(vUrl, '') || COALESCE((
        SELECT strvalorparametro
        FROM configuracion.configuracion_siente
        WHERE strcodigoparametro = 'nombreContextoSiente'
    ), '');

    SELECT plantillahtml, asunto_correo
    INTO vPlantillaHTML, vAsunto
    FROM alarmas.alarma_plantilla
    WHERE idevento = 31
      AND estado = true
    LIMIT 1;

    IF vPlantillaHTML IS NULL OR btrim(vPlantillaHTML) = '' THEN
        vPlantillaHTML := '<html><body><p>Hola [NombreUsuario], Usted tiene un seguimiento que amerita de su atención: [numero] que fue creado el dia [fecha_creacion] y modificado el [fecha_modificacion].</p><p><a href="[URL]">Ir a Siente</a></p></body></html>';
    END IF;

    SELECT
        r.id,
        r.codigo,
        r.contrato_id,
        r.fecha_creacion,
        r.fecha_modificacion
    INTO vReport
    FROM seguimientos.payment_tracking_reports r
    WHERE r.contrato_id = p_contrato_id::text
    ORDER BY r.fecha_creacion DESC NULLS LAST, r.id DESC
    LIMIT 1;

    IF vReport.id IS NULL THEN
        RETURN false;
    END IF;

    FOR vDestinatario IN
        SELECT DISTINCT
            c.intidcontrato,
            ju.email_usuario AS email
        FROM contrato c
        JOIN autenticacion.jsf_usuario ju
          ON c.intidsupervisor = ju.usu_ter_cdigo
        WHERE c.intidcontrato = p_contrato_id
          AND ju.email_usuario IS NOT NULL
          AND btrim(ju.email_usuario) <> ''
    LOOP
        vHtml := vPlantillaHTML;
        vHtml := REPLACE(vHtml, '[LOGO]', COALESCE(vLogo, ''));
        vHtml := REPLACE(vHtml, '[LOGO2]', COALESCE(vLogoFooter, ''));
        vHtml := REPLACE(vHtml, '[URL]', COALESCE(vUrl, ''));
        vHtml := REPLACE(vHtml, '[NombreUsuario]', 'Supervisor');
        vHtml := REPLACE(vHtml, '[numero]', COALESCE(vReport.codigo, 'No disponible'));
        vHtml := REPLACE(
            vHtml,
            '[fecha_creacion]',
            COALESCE(TO_CHAR(vReport.fecha_creacion, 'YYYY-MM-DD HH24:MI'), 'No disponible')
        );
        vHtml := REPLACE(
            vHtml,
            '[fecha_modificacion]',
            COALESCE(
                TO_CHAR(COALESCE(vReport.fecha_modificacion, vReport.fecha_creacion), 'YYYY-MM-DD HH24:MI'),
                'No disponible'
            )
        );

        INSERT INTO envio_correo (
            email_remitente,
            email_destinatarios,
            email_destinatarios_cc,
            email_destinatarios_co,
            contenido,
            estado,
            asunto_correo
        )
        VALUES (
            vEmailEnvio,
            vDestinatario.email,
            NULL,
            NULL,
            vHtml,
            true,
            COALESCE(NULLIF(vAsunto, ''), 'NOTIFICACIÓN AL SUPERVISOR')
        );
    END LOOP;

    RETURN true;
END
$function$;
