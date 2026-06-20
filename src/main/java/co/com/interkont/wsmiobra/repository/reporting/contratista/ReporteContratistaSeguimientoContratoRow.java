package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Proyección BIRT {@code Datos_seguimiento}. */
public interface ReporteContratistaSeguimientoContratoRow {

    String getIdTipoPago();

    LocalDate getFechaInicioPeriodo();

    LocalDate getFechaFinPeriodo();

    Integer getNumeroPago();

    String getCantidadTotalPagos();

    BigDecimal getValorPago();

    String getNumeroFactura();

    LocalDate getFechaFactura();

    BigDecimal getValorIva();
}
