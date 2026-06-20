package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Fuentes_financiamiento}. */
public interface ReporteContratistaDatosPresupuestalesRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT 'Contrato' AS amparo, "
                    + "ter.strnombrecompleto AS entidad, "
                    + "fuentes.cdp AS cdp, "
                    + "fuentes.fecha_cpd AS fechaCpd, "
                    + "fuentes.valor_cpd AS valorCpd, "
                    + "fuentes.rpc AS rpc, "
                    + "fuentes.fecha_rc_rp AS fechaRcRp, "
                    + "fuentes.valor_rc_rp AS valorRcRp "
                    + "FROM planoperativo.fuenterecursosconvenio fuentes "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON fuentes.fkconvenio = CAST(report.contrato_id AS INTEGER) "
                    + "LEFT JOIN autenticacion.tercero ter ON fuentes.fkentidad = ter.intcodigo "
                    + "WHERE report.id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteContratistaDatosPresupuestalesRow> findByReportId(Integer reportId);
}
