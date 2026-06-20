package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.math.BigDecimal;

/** Proyección BIRT {@code Total_cotizado} (CTE contrato). */
public interface ReporteContratistaTotalCotizadoRow {

    BigDecimal getTotalACotizar();

    BigDecimal getTotalCotizado();

    BigDecimal getDiferencia();
}
