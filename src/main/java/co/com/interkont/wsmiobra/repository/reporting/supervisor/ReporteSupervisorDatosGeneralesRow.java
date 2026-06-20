package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Proyección dataset BIRT {@code Datos_Generales} (supervisor). */
public interface ReporteSupervisorDatosGeneralesRow {

    LocalDate getFechaActual();

    String getCodigoReporte();

    String getNumeroContrato();

    String getContratista();

    Integer getIdTipoContratista();

    String getTipoContratista();

    String getIdentifContratista();

    String getNumeroCuentaBancaria();

    String getTipoCuentaBancaria();

    String getNombreBanco();

    String getIdentifRepresentante();

    String getRepresentanteLegal();

    String getTipoContrato();

    LocalDate getFechaTerminacionActual();

    BigDecimal getValorContrato();

    String getSupervisor();
}
