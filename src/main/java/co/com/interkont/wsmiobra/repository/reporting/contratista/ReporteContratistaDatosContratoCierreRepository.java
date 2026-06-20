package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Datos de cierre desde {@code public.contrato}. */
public interface ReporteContratistaDatosContratoCierreRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT c.datefechafin AS fechaTerminacionFinal, "
                    + "c.numvlrcontrato AS valorFinalContrato "
                    + "FROM public.contrato c "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON c.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "WHERE report.id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteContratistaDatosContratoCierreRow> findByReportId(Integer reportId);
}
