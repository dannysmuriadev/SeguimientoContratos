package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Datos_Generales} del informe supervisor. */
public interface ReporteSupervisorDatosGeneralesRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT CURRENT_DATE AS fechaActual, "
                    + "report.codigo AS codigoReporte, "
                    + "c.strnumcontrato AS numeroContrato, "
                    + "tercc.strnombrecompleto AS contratista, "
                    + "tercc.int_tipo_persona_juridica AS idTipoContratista, "
                    + "tipocc.strnombretipotercero AS tipoContratista, "
                    + "CAST(tercc.intcedula AS VARCHAR) AS identifContratista, "
                    + "tercc.numero_cuenta_bancaria AS numeroCuentaBancaria, "
                    + "CASE WHEN tercc.tipo_cuenta_bancaria = 'A' THEN 'Ahorros' "
                    + "WHEN tercc.tipo_cuenta_bancaria = 'C' THEN 'Corriente' "
                    + "ELSE NULL END AS tipoCuentaBancaria, "
                    + "tercc.nombre_banco AS nombreBanco, "
                    + "CAST(reprecc.identificacion AS VARCHAR) AS identifRepresentante, "
                    + "reprecc.nombre_completo AS representanteLegal, "
                    + "tipoc.strdesctipocontrato AS tipoContrato, "
                    + "c.datefechafin AS fechaTerminacionActual, "
                    + "c.numvlrcontrato AS valorContrato, "
                    + "super.strnombrecompleto AS supervisor "
                    + "FROM public.contrato c "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON c.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "LEFT JOIN public.contratocontratista cc ON c.intidcontrato = cc.intidcontrato "
                    + "LEFT JOIN autenticacion.tercero tercc ON cc.intcodigo = tercc.intcodigo "
                    + "LEFT JOIN autenticacion.tipotercero tipocc "
                    + "ON tercc.intcodigotipotercero = tipocc.intcodigotipotercero "
                    + "LEFT JOIN public.tipocontrato tipoc ON c.inttipocontrato = tipoc.inttipocontrato "
                    + "LEFT JOIN autenticacion.representante_legal reprecc ON tercc.intcodigo = reprecc.fk_tercero "
                    + "LEFT JOIN autenticacion.tercero super ON c.intidsupervisor = super.intcodigo "
                    + "WHERE report.id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteSupervisorDatosGeneralesRow> findByReportId(Integer reportId);
}
