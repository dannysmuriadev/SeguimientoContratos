package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.math.BigDecimal;

/**
 * Proyección nativa para {@link ReporteContratistaPilaPeriodoRepository} (dataset BIRT PILA, periodo).
 */
public interface ReporteContratistaPilaPeriodoRow {

    Integer getReportId();

    BigDecimal getValorHonorarios();

    String getCotizaPension();

    String getNivelRiesgoArl();

    BigDecimal getValorCotizado();

    BigDecimal getValorBase();

    BigDecimal getValorEps();

    BigDecimal getValorAfp();

    BigDecimal getValorArl();

    BigDecimal getTotalACotizar();

    BigDecimal getDiferencia();
}
