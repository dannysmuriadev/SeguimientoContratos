package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code cesion}. */
public interface ReporteContratistaCesionRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT CASE WHEN mod.strtipocesion = 'CESION_POSICION_CONTRACTUAL' "
                    + "THEN 'Cesión Posición Contractual' "
                    + "WHEN mod.strtipocesion = 'CESION_DERECHOS_ECONOMICOS' "
                    + "THEN 'Cesión Derechos Económicos' ELSE '' END AS strtipocesion, "
                    + "mod.strnombrecedente AS strnombrecedente, "
                    + "mod.stridentificacioncedente AS stridentificacioncedente, "
                    + "mod.strnombrecesionarioecon AS strnombrecesionarioecon, "
                    + "mod.stridentificacioncesionarioecon AS stridentificacioncesionarioecon "
                    + "FROM public.modificacioncontrato mod "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON mod.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "WHERE report.id = CAST(?1 AS INTEGER) AND mod.strtipocesion IS NOT NULL "
                    + "ORDER BY mod.datefechamodificacionseleccionada ASC",
            nativeQuery = true)
    List<ReporteContratistaCesionRow> findByReportId(Integer reportId);
}
