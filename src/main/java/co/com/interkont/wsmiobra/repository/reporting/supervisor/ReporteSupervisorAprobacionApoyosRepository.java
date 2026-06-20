package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Aprobacion_apoyos}. */
public interface ReporteSupervisorAprobacionApoyosRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT CASE WHEN val.support_type_id = 1 THEN 'Técnico' "
                    + "WHEN val.support_type_id = 2 THEN 'Jurídico' "
                    + "WHEN val.support_type_id = 3 THEN 'Financiero' "
                    + "WHEN val.support_type_id = 4 THEN 'Administrativo' "
                    + "ELSE NULL END || ': ' || ter.strnombrecompleto AS apoyo "
                    + "FROM seguimientos.payment_tracking_support_validation_approvals val "
                    + "LEFT JOIN autenticacion.tercero ter ON val.third_party_id = ter.intcodigo "
                    + "WHERE val.report_id = CAST(?1 AS INTEGER) AND val.status = 'APROBADO'",
            nativeQuery = true)
    List<ReporteSupervisorAprobacionApoyosRow> findByReportId(Integer reportId);
}
