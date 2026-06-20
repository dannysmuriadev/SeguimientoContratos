package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Formas_pago_mod}. */
public interface ReporteSupervisorFormasPagoModRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT forma_pago AS formaPago, fecha_modf AS fechaModf, descripcion "
                    + "FROM ( "
                    + "SELECT ROW_NUMBER() OVER (ORDER BY fecha_modf ASC) AS fila, "
                    + "'Forma de pago de la modificación ' "
                    + "|| ROW_NUMBER() OVER (ORDER BY fecha_modf ASC) AS forma_pago, "
                    + "fecha_modf, descripcion, strformapagoadicion, strformapagocesion "
                    + "FROM ( "
                    + "SELECT mod.datefechamodificacionseleccionada AS fecha_modf, "
                    + "mod.strformapagoadicion, mod.strformapagocesion, "
                    + "'Adición: ' || COALESCE(mod.strformapagoadicion, '') || CHR(10) || CHR(10) "
                    + "|| 'Cesión: ' || COALESCE(mod.strformapagocesion, '') AS descripcion "
                    + "FROM public.modificacioncontrato mod "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON mod.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "WHERE report.id = CAST(?1 AS INTEGER) "
                    + "UNION ALL "
                    + "SELECT sus.fechaini AS fecha_modf, "
                    + "NULL AS strformapagoadicion, NULL AS strformapagocesion, NULL AS descripcion "
                    + "FROM public.suspensioncontrato sus "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON sus.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "WHERE report.id = CAST(?2 AS INTEGER) "
                    + ") modificaciones "
                    + ") numeradas "
                    + "WHERE strformapagoadicion IS NOT NULL OR strformapagocesion IS NOT NULL "
                    + "ORDER BY fila",
            nativeQuery = true)
    List<ReporteSupervisorFormasPagoModRow> findByReportId(Integer reportId, Integer reportId2);
}
