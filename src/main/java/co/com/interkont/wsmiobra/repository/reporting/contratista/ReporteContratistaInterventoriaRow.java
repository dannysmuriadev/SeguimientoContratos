package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.time.LocalDate;

/** Proyección BIRT {@code Interventoria}. */
public interface ReporteContratistaInterventoriaRow {

    Integer getIntidcontrato();

    String getStrnumcontrato();

    LocalDate getFechaSuscripcion();

    String getContratista();

    String getIdentificacion();
}
