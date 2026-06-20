package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/**
 * Dataset BIRT {@code PILA}: honorarios y cotizaciones del periodo ({@code report_id}).
 */
public interface ReporteContratistaPilaPeriodoRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "WITH base_cotizacion AS ( "
                    + "SELECT "
                    + "pila.report_id AS reportId, "
                    + "pila.valor_honorarios AS valorHonorarios, "
                    + "CASE WHEN pila.cotiza_pension = true THEN 'Si' "
                    + "WHEN pila.cotiza_pension = false THEN 'No' "
                    + "ELSE NULL END AS cotizaPension, "
                    + "pila.nivel_riesgo_arl AS nivelRiesgoArl, "
                    + "pila.valor_cotizado AS valorCotizado, "
                    + "CASE "
                    + "WHEN pila.valor_honorarios > 1750905 "
                    + "THEN GREATEST(pila.valor_honorarios * 0.4, 1750905) "
                    + "ELSE pila.valor_honorarios "
                    + "END AS valorBase, "
                    + "CAST(REPLACE(SUBSTRING(pila.nivel_riesgo_arl FROM '\\(([^)]+)%\\)'), ',', '.') AS numeric) "
                    + "/ 100 AS porcentajeArl "
                    + "FROM seguimientos.payment_tracking_step_pila pila "
                    + ") "
                    + "SELECT "
                    + "reportId, "
                    + "valorHonorarios, "
                    + "cotizaPension, "
                    + "nivelRiesgoArl, "
                    + "valorCotizado, "
                    + "valorBase, "
                    + "valorBase * 0.125 AS valorEps, "
                    + "valorBase * 0.16 AS valorAfp, "
                    + "valorBase * porcentajeArl AS valorArl, "
                    + "valorBase * (0.125 + 0.16 + porcentajeArl) AS totalACotizar, "
                    + "valorBase * (0.125 + 0.16 + porcentajeArl) - valorCotizado AS diferencia "
                    + "FROM base_cotizacion "
                    + "WHERE reportId = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteContratistaPilaPeriodoRow> findByReportId(Integer reportId);
}
