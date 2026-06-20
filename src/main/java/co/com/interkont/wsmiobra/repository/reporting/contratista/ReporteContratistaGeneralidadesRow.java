package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.time.LocalDate;

/**
 * Proyección nativa para {@link ReporteContratistaGeneralidadesRepository};
 * alias SQL alineados con getters.
 */
public interface ReporteContratistaGeneralidadesRow {

    LocalDate getFechaInicio();

    String getCodigoReporte();

    String getNumeroContrato();

    String getNumeroRatificacion();

    Integer getTipoPersonaJuridica();

    String getTipoContrato();

    String getNombreContratista();

    String getDocumentoContratista();

    String getNombreRepresentanteLegal();

    String getDocumentoRepresentanteLegal();

    String getObjetoContrato();

    String getDependencia();

    String getContratante();

    String getLugarEjecucion();

    String getCorreoContratista();

    String getValorHonorariosSinIva();

    String getValorIva();

    String getDerivadoOrdenCompra();

    String getDerivadoOrdenProveeduria();
}
