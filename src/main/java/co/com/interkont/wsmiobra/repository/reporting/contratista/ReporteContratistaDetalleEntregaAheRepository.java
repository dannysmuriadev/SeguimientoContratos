package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Detalle_entrega} (incluye {@code analisis_ejecucion}). */
public interface ReporteContratistaDetalleEntregaAheRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT ex.analisis_ejecucion AS analisisEjecucion, "
                    + "del.departamento || ', ' || del.municipio AS municipio, "
                    + "MAX(CASE WHEN del.actividad_kit = 'Kit Alimentario' THEN del.cantidad END) AS kitAlimentario, "
                    + "MAX(CASE WHEN del.actividad_kit = 'Kit de Aseo' THEN del.cantidad END) AS kitAseo, "
                    + "MAX(CASE WHEN del.actividad_kit = 'Kit de Cocina' THEN del.cantidad END) AS kitCocina, "
                    + "MAX(CASE WHEN del.actividad_kit = 'Hamacas' THEN del.cantidad END) AS hamacas, "
                    + "MAX(CASE WHEN del.actividad_kit = 'Sábanas' THEN del.cantidad END) AS sabanas, "
                    + "MAX(CASE WHEN del.actividad_kit = 'Toldillos' THEN del.cantidad END) AS toldillos "
                    + "FROM seguimientos.payment_tracking_step_ahe_execution ex "
                    + "INNER JOIN seguimientos.payment_tracking_reports report ON ex.report_id = report.id "
                    + "INNER JOIN public.contrato c ON CAST(report.contrato_id AS INTEGER) = c.intidcontrato "
                    + "LEFT JOIN seguimientos.payment_tracking_step_ahe_deliveries del "
                    + "ON ex.id = del.ahe_execution_id "
                    + "WHERE ex.report_id = CAST(?1 AS INTEGER) "
                    + "GROUP BY ex.analisis_ejecucion, del.departamento, del.municipio",
            nativeQuery = true)
    List<ReporteContratistaDetalleEntregaAheRow> findByReportId(Integer reportId);
}
