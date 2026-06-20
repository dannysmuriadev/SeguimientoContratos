package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Lugar_ejecucion}. */
public interface ReporteSupervisorLugarEjecucionRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT loc.departamento || ' - ' || loc.municipio AS lugarEjecucion, "
                    + "loc.porcentaje_inversion AS porcentajeInversion "
                    + "FROM seguimientos.payment_tracking_step_tracking track "
                    + "LEFT JOIN seguimientos.payment_tracking_execution_locations loc "
                    + "ON track.id = loc.tracking_id "
                    + "WHERE track.report_id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteSupervisorLugarEjecucionRow> findByReportId(Integer reportId);
}
