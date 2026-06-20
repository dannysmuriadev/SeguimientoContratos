package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Proyección dataset BIRT {@code Modificaciones_suspensiones}. */
public interface ReporteSupervisorModificacionesRow {

    String getTipoMod();

    LocalDate getFechaModf();

    LocalDate getFechaInicio();

    LocalDate getFechaFin();

    BigDecimal getValorModf();

    LocalDate getFechareinicio();
}
