package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Total_cotizado}. */
public interface ReporteContratistaTotalCotizadoRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "WITH contrato_informe AS ( "
                    + "SELECT CAST(contrato_id AS INTEGER) AS contrato_id "
                    + "FROM seguimientos.payment_tracking_reports WHERE id = CAST(?1 AS INTEGER) "
                    + "), promedio_arl AS ( "
                    + "SELECT r.contrato_id, "
                    + "AVG(CAST(REPLACE(SUBSTRING(p.nivel_riesgo_arl FROM '\\(([^)]+)%\\)'), ',', '.') "
                    + "AS numeric) / 100) AS arl_promedio, "
                    + "SUM(p.valor_cotizado) AS total_cotizado "
                    + "FROM seguimientos.payment_tracking_step_pila p "
                    + "JOIN seguimientos.payment_tracking_reports r ON p.report_id = r.id "
                    + "WHERE CAST(r.contrato_id AS INTEGER) = (SELECT contrato_id FROM contrato_informe) "
                    + "GROUP BY r.contrato_id "
                    + "), contrato_base AS ( "
                    + "SELECT c.intidcontrato, c.numvlrcontrato, "
                    + "CASE WHEN c.numvlrcontrato * 0.4 < 1750905 THEN 1750905 "
                    + "ELSE c.numvlrcontrato * 0.4 END AS valor_base "
                    + "FROM public.contrato c "
                    + "WHERE c.intidcontrato = (SELECT contrato_id FROM contrato_informe) "
                    + ") "
                    + "SELECT cb.valor_base * (0.125 + 0.16 + pa.arl_promedio) AS totalACotizar, "
                    + "pa.total_cotizado AS totalCotizado, "
                    + "cb.valor_base * (0.125 + 0.16 + pa.arl_promedio) - pa.total_cotizado AS diferencia "
                    + "FROM contrato_base cb "
                    + "LEFT JOIN promedio_arl pa ON cb.intidcontrato = CAST(pa.contrato_id AS INTEGER)",
            nativeQuery = true)
    List<ReporteContratistaTotalCotizadoRow> findByReportId(Integer reportId);
}
