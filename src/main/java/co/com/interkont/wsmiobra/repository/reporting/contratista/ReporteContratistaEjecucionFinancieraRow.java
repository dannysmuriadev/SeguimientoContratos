package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Proyección BIRT {@code Ejecucion_financiera}. */
public interface ReporteContratistaEjecucionFinancieraRow {

    String getNumeroFactura();

    LocalDate getFechaCorte();

    BigDecimal getValorCobrado();

    BigDecimal getAcumulado();

    BigDecimal getSaldoPendiente();

    BigDecimal getPorcentajeAcumulado();

    BigDecimal getPorcentajeSaldoPendiente();

    Integer getDiasEjecutados();

    BigDecimal getPorcentajeEjecutado();

    String getEjecucionFisica();
}
