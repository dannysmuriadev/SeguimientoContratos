package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/**
 * Dataset BIRT {@code Datos_Generales}: datos contractuales y del contratista por reporte.
 */
public interface ReporteContratistaDatosGeneralesRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT CURRENT_DATE AS fechaActual, "
                    + "report.codigo AS codigoReporte, "
                    + "report.contrato_id AS contratoId, "
                    + "c.strnumcontrato AS numeroContrato, "
                    + "tercc.strnombrecompleto AS contratista, "
                    + "tercc.int_tipo_persona_juridica AS idTipoContratista, "
                    + "CASE "
                    + "WHEN tercc.int_tipo_persona_juridica = 1 THEN 'Persona Natural' "
                    + "WHEN tercc.int_tipo_persona_juridica = 2 THEN 'Persona Jurídica' "
                    + "ELSE 'Dato no encontrado' END AS tipoContratista, "
                    + "CAST(tercc.intcedula AS VARCHAR) AS identifContratista, "
                    + "tercc.stremail AS correoContratista, "
                    + "CAST(reprecc.identificacion AS VARCHAR) AS identifRepresentante, "
                    + "reprecc.nombre_completo AS representanteLegal, "
                    + "c.inttipocontrato AS idTipoContrato, "
                    + "tipoc.strdesctipocontrato AS tipoContrato, "
                    + "c.textobjeto AS objetoContrato, "
                    + "terct.strnombrecompleto AS contratante, "
                    + "c.datefechaini AS fechaSuscripcion, "
                    + "c.datefechafin AS fechaTerminacionActual, "
                    + "c.fechaactaini AS fechaInicio, "
                    + "c.numvlrcontrato AS valorContrato, "
                    + "c.desc_forma_pago AS descFormaPago, "
                    + "dep.nombre AS dependencia "
                    + "FROM public.contrato c "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON c.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "LEFT JOIN public.contratocontratista cc ON c.intidcontrato = cc.intidcontrato "
                    + "LEFT JOIN autenticacion.tercero tercc ON cc.intcodigo = tercc.intcodigo "
                    + "LEFT JOIN public.tipocontrato tipoc ON c.inttipocontrato = tipoc.inttipocontrato "
                    + "LEFT JOIN autenticacion.representante_legal reprecc ON tercc.intcodigo = reprecc.fk_tercero "
                    + "LEFT JOIN autenticacion.tercero terct ON c.intentidad = terct.intcodigo "
                    + "LEFT JOIN autenticacion.dependencia dep ON c.id_dependencia = dep.id "
                    + "WHERE report.id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteContratistaDatosGeneralesRow> findByReportId(Integer reportId);
}
