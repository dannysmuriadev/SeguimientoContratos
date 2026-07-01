package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Datos_seguimiento} del informe supervisor. */
public interface ReporteSupervisorSeguimientoRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT report.codigo AS codigoReporte, "
                    + "report.tipo_pago AS idTipoPago, "
                    + "report.fecha_inicio AS fechaInicioPeriodo, "
                    + "report.fecha_fin AS fechaFinPeriodo, "
                    + "track.numero_factura AS numeroFactura, "
                    + "track.fecha_factura AS fechaFactura, "
                    + "track.valor_iva AS valorIva, "
                    + "report.valor_pago AS valorPago, "
                    + "CASE "
                    + "WHEN track.numero_ratificacion IS NULL OR BTRIM(track.numero_ratificacion) = '' "
                    + "THEN 'No aplica' "
                    + "ELSE track.numero_ratificacion END AS numeroRatificacion, "
                    + "CASE WHEN TRIM(TO_CHAR(report.fecha_fin, 'Mon')) = 'Jan' THEN 'Ene' "
                    + "WHEN TRIM(TO_CHAR(report.fecha_fin, 'Mon')) = 'Apr' THEN 'Abr' "
                    + "WHEN TRIM(TO_CHAR(report.fecha_fin, 'Mon')) = 'Aug' THEN 'Ago' "
                    + "WHEN TRIM(TO_CHAR(report.fecha_fin, 'Mon')) = 'Dec' THEN 'Dic' "
                    + "ELSE TRIM(TO_CHAR(report.fecha_fin, 'Mon')) END "
                    + "|| ' - ' || EXTRACT(YEAR FROM report.fecha_fin) AS periodoInformado, "
                    + "hea.unit_executor AS unitExecutor "
                    + "FROM seguimientos.payment_tracking_reports report "
                    + "LEFT JOIN seguimientos.payment_tracking_step_tracking track "
                    + "ON report.id = track.report_id "
                    + "LEFT JOIN seguimientos.payment_tracking_support_validation_admin_header hea "
                    + "ON report.id = hea.report_id "
                    + "WHERE report.id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteSupervisorSeguimientoRow> findByReportId(Integer reportId);
}
