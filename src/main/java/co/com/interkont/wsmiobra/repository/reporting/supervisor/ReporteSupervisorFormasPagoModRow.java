package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.time.LocalDate;

/** Proyección dataset BIRT {@code Formas_pago_mod}. */
public interface ReporteSupervisorFormasPagoModRow {

    String getFormaPago();

    LocalDate getFechaModf();

    String getDescripcion();
}
