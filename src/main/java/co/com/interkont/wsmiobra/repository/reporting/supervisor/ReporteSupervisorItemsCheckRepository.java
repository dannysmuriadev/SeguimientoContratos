package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code items_check_supervisor}. */
public interface ReporteSupervisorItemsCheckRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT cat.certification_text AS item "
                    + "FROM seguimientos.payment_tracking_supervisor_certification_items it "
                    + "LEFT JOIN seguimientos.payment_tracking_catalog_supervisor_certifications cat "
                    + "ON it.catalog_id = cat.id "
                    + "WHERE it.report_id = CAST(?1 AS INTEGER) AND it.checked = true",
            nativeQuery = true)
    List<ReporteSupervisorItemsCheckRow> findByReportId(Integer reportId);
}
