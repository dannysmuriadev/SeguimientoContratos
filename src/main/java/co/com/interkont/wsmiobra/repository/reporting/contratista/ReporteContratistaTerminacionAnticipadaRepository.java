package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code terminacion_anticipada}. */
public interface ReporteContratistaTerminacionAnticipadaRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT mod.datefechasuscripcionterminacion AS datefechasuscripcionterminacion, "
                    + "mod.datefechaterminacionanticipada AS datefechaterminacionanticipada, "
                    + "mod.numvalorejecutadoterminacion AS numvalorejecutadoterminacion "
                    + "FROM public.modificacioncontrato mod "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON mod.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "WHERE report.id = CAST(?1 AS INTEGER) "
                    + "AND mod.datefechaterminacionanticipada IS NOT NULL",
            nativeQuery = true)
    List<ReporteContratistaTerminacionAnticipadaRow> findByReportId(Integer reportId);
}
