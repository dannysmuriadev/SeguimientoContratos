package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Modificaciones_suspensiones} (UNION modificaciones + suspensiones). */
public interface ReporteContratistaModificacionesRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT * FROM ( "
                    + "SELECT mod.strtipomodificacion AS tipoMod, "
                    + "mod.datefechamodificacionseleccionada AS fechaModf, "
                    + "COALESCE(mod.datefechaini, "
                    + "CASE WHEN mod.datefechafinalizacion IS NOT NULL THEN mod.datefechafin END) AS fechaInicio, "
                    + "COALESCE(mod.datefechafinalizacion, mod.datefechafin) AS fechaFin, "
                    + "mod.numvlrnuevo - mod.numvlrcontrato AS valorModf, "
                    + "CAST(NULL AS date) AS fechareinicio "
                    + "FROM public.modificacioncontrato mod "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON mod.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "WHERE report.id = CAST(?1 AS INTEGER) "
                    + "UNION ALL "
                    + "SELECT 'Suspensión' AS tipoMod, "
                    + "sus.fechaini AS fechaModf, "
                    + "sus.fechaini AS fechaInicio, "
                    + "sus.fechafin AS fechaFin, "
                    + "CAST(NULL AS numeric) AS valorModf, "
                    + "sus.fechafin AS fechareinicio "
                    + "FROM public.suspensioncontrato sus "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON sus.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "WHERE report.id = CAST(?2 AS INTEGER) "
                    + ") modificaciones ORDER BY 2 ASC",
            nativeQuery = true)
    List<ReporteContratistaModificacionesRow> findByReportId(Integer reportId, Integer reportId2);
}
