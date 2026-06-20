package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/**
 * Consulta monolítica legada de generalidades.
 *
 * @deprecated Sustituida por {@link ReporteContratistaDatosGeneralesRepository} y repos T015–T018.
 *             Se conserva temporalmente por compatibilidad; no usar en {@code ReporteContratistaData}.
 */
@Deprecated
public interface ReporteContratistaGeneralidadesRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT "
                    + "ptst.fecha_inicio AS fechaInicio, "
                    + "ptr.codigo AS codigoReporte, "
                    + "c.strnumcontrato AS numeroContrato, "
                    + "ptst.numero_ratificacion AS numeroRatificacion, "
                    + "t.int_tipo_persona_juridica AS tipoPersonaJuridica, "
                    + "t2.strdesctipocontrato AS tipoContrato, "
                    + "t.strnombrecompleto AS nombreContratista, "
                    + "CAST(t.intcedula AS VARCHAR) AS documentoContratista, "
                    + "rl.nombre_completo AS nombreRepresentanteLegal, "
                    + "CAST(rl.identificacion AS VARCHAR) AS documentoRepresentanteLegal, "
                    + "c.textobjeto AS objetoContrato, "
                    + "t.stremail AS correoContratista, "
                    + "CAST(ptst.valor_pago AS VARCHAR) AS valorHonorariosSinIva, "
                    + "CAST(ptst.valor_iva AS VARCHAR) AS valorIva, "
                    + "(SELECT STRING_AGG(TRIM(inner_el.municipio), ', ' ORDER BY inner_el.municipio) "
                    + "FROM seguimientos.payment_tracking_execution_locations inner_el "
                    + "WHERE inner_el.contrato_id = ptr.contrato_id "
                    + "AND inner_el.municipio IS NOT NULL "
                    + "AND TRIM(inner_el.municipio) <> '') AS lugarEjecucion, "
                    + "CAST(NULL AS VARCHAR) AS dependencia, "
                    + "CAST(NULL AS VARCHAR) AS contratante, "
                    + "'NO' AS derivadoOrdenCompra, "
                    + "'NO' AS derivadoOrdenProveeduria "
                    + "FROM seguimientos.payment_tracking_reports ptr "
                    + "JOIN seguimientos.payment_tracking_step_tracking ptst ON ptr.id = ptst.report_id "
                    + "JOIN contrato c ON c.intidcontrato = CAST(ptr.contrato_id AS INTEGER) "
                    + "LEFT JOIN contratocontratista c2 ON c.intidcontrato = c2.intidcontrato "
                    + "LEFT JOIN autenticacion.tercero t ON c2.intcodigo = t.intcodigo "
                    + "JOIN tipocontrato t2 ON c.inttipocontrato = t2.inttipocontrato "
                    + "LEFT JOIN autenticacion.representante_legal rl ON rl.fk_tercero = t.intcodigo "
                    + "WHERE ptr.id = CAST(?1 AS INTEGER) "
                    + "ORDER BY ptr.id DESC "
                    + "LIMIT 1",
            nativeQuery = true)
    List<ReporteContratistaGeneralidadesRow> findByReportId(Integer reportId);
}
