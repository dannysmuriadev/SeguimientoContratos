package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Datos_seguimiento}. */
public interface ReporteContratistaSeguimientoContratoRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT report.tipo_pago AS idTipoPago, "
                    + "report.fecha_inicio AS fechaInicioPeriodo, "
                    + "report.fecha_fin AS fechaFinPeriodo, "
                    + "report.numero_pago AS numeroPago, "
                    + "' De ' || report.cantidad_total_pagos AS cantidadTotalPagos, "
                    + "report.valor_pago AS valorPago, "
                    + "track.numero_factura AS numeroFactura, "
                    + "track.fecha_factura AS fechaFactura, "
                    + "track.valor_iva AS valorIva "
                    + "FROM seguimientos.payment_tracking_reports report "
                    + "LEFT JOIN seguimientos.payment_tracking_step_tracking track "
                    + "ON report.id = track.report_id "
                    + "WHERE report.id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteContratistaSeguimientoContratoRow> findByReportId(Integer reportId);
}
