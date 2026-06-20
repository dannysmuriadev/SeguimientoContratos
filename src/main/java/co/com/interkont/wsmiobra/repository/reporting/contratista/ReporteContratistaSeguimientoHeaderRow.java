package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.math.BigDecimal;

/**
 * Proyección nativa para {@link ReporteContratistaSeguimientoHeaderRepository}
 * (campos de cabecera desde {@code payment_tracking_step_tracking}).
 */
public interface ReporteContratistaSeguimientoHeaderRow {

    String getNumeroRatificacion();

    BigDecimal getValorIva();
}
