package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Datos_supervisor}. */
public interface ReporteSupervisorComentariosRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT super.comentarios_finales AS comentariosFinales "
                    + "FROM seguimientos.payment_tracking_step_supervisor_certification super "
                    + "WHERE super.report_id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteSupervisorComentariosRow> findByReportId(Integer reportId);
}
