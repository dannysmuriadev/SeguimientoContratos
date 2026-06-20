package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/**
 * Dataset BIRT {@code Lugar_ejecucion}: municipios concatenados del periodo del reporte.
 */
public interface ReporteContratistaLugarEjecucionRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT string_agg(loc.departamento || ' - ' || loc.municipio, ', ') AS lugarEjecucion "
                    + "FROM seguimientos.payment_tracking_step_tracking track "
                    + "LEFT JOIN seguimientos.payment_tracking_execution_locations loc "
                    + "ON track.id = loc.tracking_id "
                    + "WHERE track.report_id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteContratistaLugarEjecucionRow> findByReportId(Integer reportId);
}
