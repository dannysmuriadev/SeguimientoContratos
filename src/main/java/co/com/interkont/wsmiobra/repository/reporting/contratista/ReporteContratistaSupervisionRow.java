package co.com.interkont.wsmiobra.repository.reporting.contratista;

/** Proyección BIRT {@code supervisores} (fechas ya formateadas en SQL). */
public interface ReporteContratistaSupervisionRow {

    String getSupervisor();

    String getDatefecinicio();

    String getDatefecfin();

    String getCargo();
}
