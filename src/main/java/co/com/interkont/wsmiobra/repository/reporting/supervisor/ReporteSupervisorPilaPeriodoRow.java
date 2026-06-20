package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.math.BigDecimal;

/** Proyección dataset BIRT {@code PILA} (periodo del reporte supervisor). */
public interface ReporteSupervisorPilaPeriodoRow {

    BigDecimal getValorHonorarios();

    String getNivelRiesgoArl();

    BigDecimal getValorCotizado();
}
