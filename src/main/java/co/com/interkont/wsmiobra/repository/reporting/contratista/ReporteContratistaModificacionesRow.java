package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Proyección BIRT {@code Modificaciones_suspensiones}. */
public interface ReporteContratistaModificacionesRow {

    String getTipoMod();

    LocalDate getFechaModf();

    LocalDate getFechaInicio();

    LocalDate getFechaFin();

    BigDecimal getValorModf();

    LocalDate getFechareinicio();
}
