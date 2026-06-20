package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Proyección nativa para {@link ReporteContratistaDatosGeneralesRepository} (dataset BIRT Datos_Generales).
 */
public interface ReporteContratistaDatosGeneralesRow {

    LocalDate getFechaActual();

    String getCodigoReporte();

    Integer getContratoId();

    String getNumeroContrato();

    String getContratista();

    Integer getIdTipoContratista();

    String getTipoContratista();

    String getIdentifContratista();

    String getCorreoContratista();

    String getIdentifRepresentante();

    String getRepresentanteLegal();

    Integer getIdTipoContrato();

    String getTipoContrato();

    String getObjetoContrato();

    String getContratante();

    LocalDate getFechaSuscripcion();

    LocalDate getFechaTerminacionActual();

    LocalDate getFechaInicio();

    BigDecimal getValorContrato();

    String getDescFormaPago();

    String getDependencia();
}
