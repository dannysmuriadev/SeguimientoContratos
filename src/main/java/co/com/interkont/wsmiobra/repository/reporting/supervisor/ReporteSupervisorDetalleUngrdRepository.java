package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Detalle_UNGRD}. */
public interface ReporteSupervisorDetalleUngrdRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT ungrd.rubro_code AS idPosicion, "
                    + "ungrd.rubro_description AS posicion, "
                    + "ungrd.budget_use_id AS idPresupuestal, "
                    + "ungrd.budget_use_description AS usoPresupuestal, "
                    + "ungrd.obligated_value AS obligatedValue "
                    + "FROM seguimientos.payment_tracking_support_validation_ungrd_details ungrd "
                    + "INNER JOIN seguimientos.payment_tracking_support_validation_admin_header hea "
                    + "ON hea.id = ungrd.header_id "
                    + "WHERE hea.report_id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteSupervisorDetalleUngrdRow> findByReportId(Integer reportId);
}
