package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Consolidado_aportes_natural}. */
public interface ReporteContratistaConsolidadoAportesRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT pila.numero_planilla AS numeroPlanilla, "
                    + "CASE WHEN TRIM(TO_CHAR(report.fecha_fin, 'Mon')) = 'Jan' THEN 'Ene' "
                    + "WHEN TRIM(TO_CHAR(report.fecha_fin, 'Mon')) = 'Apr' THEN 'Abr' "
                    + "WHEN TRIM(TO_CHAR(report.fecha_fin, 'Mon')) = 'Aug' THEN 'Ago' "
                    + "WHEN TRIM(TO_CHAR(report.fecha_fin, 'Mon')) = 'Dec' THEN 'Dic' "
                    + "ELSE TRIM(TO_CHAR(report.fecha_fin, 'Mon')) END "
                    + "|| ' - ' || EXTRACT(YEAR FROM report.fecha_fin) AS periodo "
                    + "FROM seguimientos.payment_tracking_step_pila pila "
                    + "LEFT JOIN seguimientos.payment_tracking_reports report ON pila.report_id = report.id "
                    + "WHERE report.contrato_id = ( "
                    + "SELECT contrato_id FROM seguimientos.payment_tracking_reports WHERE id = CAST(?1 AS INTEGER)) "
                    + "ORDER BY pila.report_id ASC",
            nativeQuery = true)
    List<ReporteContratistaConsolidadoAportesRow> findByReportId(Integer reportId);
}
