package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Obligaciones}. */
public interface ReporteContratistaObligacionesEjecutadasRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT ROW_NUMBER() OVER (ORDER BY obl.id ASC) AS nOblicacion, "
                    + "obl.descripcion AS obligacion, "
                    + "obl.actividad AS actividad, "
                    + "obl.soporte AS soporte "
                    + "FROM seguimientos.payment_tracking_reports report "
                    + "INNER JOIN seguimientos.payment_tracking_obligations obl ON report.id = obl.report_id "
                    + "WHERE report.id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteContratistaObligacionesEjecutadasRow> findByReportId(Integer reportId);
}
