package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Detalle_SGPR}. */
public interface ReporteSupervisorDetalleSgprRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT sgpr.bpin_code AS bpinCode, "
                    + "sgpr.bpin_description AS bpinDescription, "
                    + "sgpr.obligated_value AS obligatedValue "
                    + "FROM seguimientos.payment_tracking_support_validation_spgr_details sgpr "
                    + "INNER JOIN seguimientos.payment_tracking_support_validation_admin_header hea "
                    + "ON hea.id = sgpr.header_id "
                    + "WHERE hea.report_id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteSupervisorDetalleSgprRow> findByReportId(Integer reportId);
}
