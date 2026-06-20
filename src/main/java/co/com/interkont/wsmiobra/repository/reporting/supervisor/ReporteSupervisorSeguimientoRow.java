package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Proyección dataset BIRT {@code Datos_seguimiento} (supervisor). */
public interface ReporteSupervisorSeguimientoRow {

    String getCodigoReporte();

    String getIdTipoPago();

    LocalDate getFechaInicioPeriodo();

    LocalDate getFechaFinPeriodo();

    String getNumeroFactura();

    LocalDate getFechaFactura();

    BigDecimal getValorIva();

    BigDecimal getValorPago();

    String getNumeroRatificacion();

    String getPeriodoInformado();

    String getUnitExecutor();
}
