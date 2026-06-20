package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code PILA} del informe supervisor. */
public interface ReporteSupervisorPilaPeriodoRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "WITH base_cotizacion AS ( "
                    + "SELECT pila.report_id AS reportId, "
                    + "pila.valor_honorarios AS valorHonorarios, "
                    + "pila.nivel_riesgo_arl AS nivelRiesgoArl, "
                    + "pila.valor_cotizado AS valorCotizado "
                    + "FROM seguimientos.payment_tracking_step_pila pila "
                    + ") "
                    + "SELECT valorHonorarios, nivelRiesgoArl, valorCotizado "
                    + "FROM base_cotizacion "
                    + "WHERE reportId = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteSupervisorPilaPeriodoRow> findByReportId(Integer reportId);
}
