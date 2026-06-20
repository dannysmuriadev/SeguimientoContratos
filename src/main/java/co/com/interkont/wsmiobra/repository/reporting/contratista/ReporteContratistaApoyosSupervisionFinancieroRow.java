package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.math.BigDecimal;

/** Proyección BIRT {@code Apoyos_ejercidos}. */
public interface ReporteContratistaApoyosSupervisionFinancieroRow {

    String getNumeroContrato();

    String getNombreContratista();

    String getEstado();

    BigDecimal getValor();

    BigDecimal getPorcentajeEjecucionFisica();

    BigDecimal getPorcentajeEjecucionFinanciera();

    String getObservaciones();
}
