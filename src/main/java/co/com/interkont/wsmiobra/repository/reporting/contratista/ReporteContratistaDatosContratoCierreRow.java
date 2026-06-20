package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Fecha fin y valor final del contrato (cierre). */
public interface ReporteContratistaDatosContratoCierreRow {

    LocalDate getFechaTerminacionFinal();

    BigDecimal getValorFinalContrato();
}
