package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Ejecucion_financiera}. */
public interface ReporteContratistaEjecucionFinancieraRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "WITH suspension AS ( "
                    + "SELECT sc.intidcontrato, SUM( "
                    + "(LEAST(sc.fechafin, gf.datefecha) - GREATEST(sc.fechaini, c.datefechaini) + 1)) AS dias_suspendidos "
                    + "FROM public.suspensioncontrato sc "
                    + "JOIN financiera.gestionfinanciera gf ON sc.intidcontrato = gf.intidcontrato "
                    + "JOIN public.contrato c ON sc.intidcontrato = c.intidcontrato "
                    + "WHERE gf.datefecha >= c.datefechaini AND gf.datefecha <= c.datefechafin "
                    + "AND sc.fechaini <= gf.datefecha GROUP BY sc.intidcontrato) "
                    + "SELECT gf.strnumeroacta AS numeroFactura, gf.datefecha AS fechaCorte, "
                    + "gf.numvalorpago AS valorCobrado, "
                    + "SUM(gf.numvalorpago) OVER (PARTITION BY gf.intidcontrato ORDER BY gf.oididgestionfinanciera "
                    + "ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW) AS acumulado, "
                    + "c.numvlrcontrato - SUM(gf.numvalorpago) OVER (PARTITION BY gf.intidcontrato "
                    + "ORDER BY gf.oididgestionfinanciera ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW) "
                    + "AS saldoPendiente, "
                    + "ROUND(SUM(gf.numvalorpago) OVER (PARTITION BY gf.intidcontrato ORDER BY gf.oididgestionfinanciera "
                    + "ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW) * 100 / c.numvlrcontrato, 2) AS porcentajeAcumulado, "
                    + "ROUND((c.numvlrcontrato - SUM(gf.numvalorpago) OVER (PARTITION BY gf.intidcontrato "
                    + "ORDER BY gf.oididgestionfinanciera ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW)) "
                    + "* 100 / c.numvlrcontrato, 2) AS porcentajeSaldoPendiente, "
                    + "CASE WHEN gf.datefecha > c.datefechafin THEN (c.datefechafin - c.datefechaini + 1) "
                    + "ELSE CAST((gf.datefecha - c.datefechaini + 1) - COALESCE(s.dias_suspendidos, 0) AS integer) END "
                    + "AS diasEjecutados, "
                    + "CASE WHEN gf.datefecha > c.datefechafin THEN 100 "
                    + "ELSE ROUND(((gf.datefecha - c.datefechaini + 1) - COALESCE(s.dias_suspendidos, 0)) "
                    + "* 100.0 / (c.datefechafin - c.datefechaini + 1), 2) END AS porcentajeEjecutado, "
                    + "CASE WHEN c.inttipocontrato IN (4, 22, 23, 24) THEN "
                    + "CAST(CASE WHEN gf.datefecha > c.datefechafin THEN 100 "
                    + "ELSE ROUND(((gf.datefecha - c.datefechaini + 1) - COALESCE(s.dias_suspendidos, 0)) "
                    + "* 100.0 / (c.datefechafin - c.datefechaini + 1), 2) END AS varchar) "
                    + "ELSE NULL END AS ejecucionFisica "
                    + "FROM financiera.gestionfinanciera gf "
                    + "JOIN public.contrato c ON gf.intidcontrato = c.intidcontrato "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON gf.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "LEFT JOIN suspension s ON gf.intidcontrato = s.intidcontrato "
                    + "WHERE report.id = CAST(?1 AS INTEGER) "
                    + "ORDER BY gf.oididgestionfinanciera ASC",
            nativeQuery = true)
    List<ReporteContratistaEjecucionFinancieraRow> findByReportId(Integer reportId);
}
