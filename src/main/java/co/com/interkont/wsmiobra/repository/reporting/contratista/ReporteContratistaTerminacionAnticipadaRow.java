package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Proyección BIRT {@code terminacion_anticipada}. */
public interface ReporteContratistaTerminacionAnticipadaRow {

    LocalDate getDatefechasuscripcionterminacion();

    LocalDate getDatefechaterminacionanticipada();

    BigDecimal getNumvalorejecutadoterminacion();
}
