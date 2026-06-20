package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Proyección BIRT {@code polizas}. */
public interface ReporteContratistaGarantiasRow {

    String getInstrumentoAmparo();

    String getTipoPoliza();

    String getNumeroPoliza();

    String getAseguradora();

    LocalDate getDatefechaexpedicion();

    LocalDate getDatefechainiciovigencia();

    LocalDate getDatefechaaprobacion();

    LocalDate getDatefechavecimiento();

    BigDecimal getNumvalorasegurado();
}
