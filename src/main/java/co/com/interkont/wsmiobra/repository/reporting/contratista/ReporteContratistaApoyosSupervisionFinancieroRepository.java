package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Apoyos_ejercidos}. */
public interface ReporteContratistaApoyosSupervisionFinancieroRepository
        extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT soport.numero_contrato AS numeroContrato, "
                    + "soport.nombre_contratista AS nombreContratista, "
                    + "soport.estado AS estado, "
                    + "soport.valor AS valor, "
                    + "soport.porcentaje_ejecucion_fisica AS porcentajeEjecucionFisica, "
                    + "soport.porcentaje_ejecucion_financiera AS porcentajeEjecucionFinanciera, "
                    + "soport.observaciones AS observaciones "
                    + "FROM seguimientos.payment_tracking_step_supplementary sup "
                    + "INNER JOIN seguimientos.payment_tracking_reports report ON sup.report_id = report.id "
                    + "LEFT JOIN seguimientos.payment_tracking_supplementary_supports soport "
                    + "ON sup.id = soport.supplementary_id "
                    + "WHERE sup.report_id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteContratistaApoyosSupervisionFinancieroRow> findByReportId(Integer reportId);
}
