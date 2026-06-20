package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code supervisores} (UNION historial + actual). */
public interface ReporteContratistaSupervisionRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT * FROM ( "
                    + "SELECT ter.strnombrecompleto AS supervisor, "
                    + "to_char(hist.datefecinicio, 'DD/MM/YYYY') AS datefecinicio, "
                    + "to_char(hist.datefecfin, 'DD/MM/YYYY') AS datefecfin, "
                    + "cargo.strdescripcion AS cargo "
                    + "FROM public.historialsupervisor hist "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON hist.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "LEFT JOIN autenticacion.tercero ter ON hist.intcodigo = ter.intcodigo "
                    + "LEFT JOIN autenticacion.cargo cargo ON ter.intcargo = cargo.intcargo "
                    + "WHERE report.id = CAST(?1 AS INTEGER) AND hist.id_form_supervisor IS NULL "
                    + "UNION ALL "
                    + "SELECT ter.strnombrecompleto AS supervisor, "
                    + "to_char(c.datefecinicio_supervisor, 'DD/MM/YYYY') AS datefecinicio, "
                    + "'Actual' AS datefecfin, "
                    + "cargo.strdescripcion AS cargo "
                    + "FROM public.contrato c "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON c.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "LEFT JOIN autenticacion.tercero ter ON c.intidsupervisor = ter.intcodigo "
                    + "LEFT JOIN autenticacion.cargo cargo ON ter.intcargo = cargo.intcargo "
                    + "WHERE report.id = CAST(?2 AS INTEGER) "
                    + ") supervisores ORDER BY 3 ASC",
            nativeQuery = true)
    List<ReporteContratistaSupervisionRow> findByReportId(Integer reportId, Integer reportId2);
}
