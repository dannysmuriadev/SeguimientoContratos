package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/**
 * Cabecera de seguimiento (dataset BIRT {@code Datos_seguimiento}): ratificación e IVA del periodo.
 */
public interface ReporteContratistaSeguimientoHeaderRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT CASE "
                    + "WHEN track.numero_ratificacion IS NULL OR BTRIM(track.numero_ratificacion) = '' "
                    + "THEN 'No aplica' "
                    + "ELSE track.numero_ratificacion END AS numeroRatificacion, "
                    + "track.valor_iva AS valorIva "
                    + "FROM seguimientos.payment_tracking_reports report "
                    + "LEFT JOIN seguimientos.payment_tracking_step_tracking track "
                    + "ON report.id = track.report_id "
                    + "WHERE report.id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteContratistaSeguimientoHeaderRow> findByReportId(Integer reportId);
}
