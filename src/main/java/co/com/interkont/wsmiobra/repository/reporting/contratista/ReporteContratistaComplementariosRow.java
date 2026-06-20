package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.math.BigDecimal;

/** Proyección BIRT {@code Datos_complementarios}. */
public interface ReporteContratistaComplementariosRow {

    String getTemasCargo();

    String getAfiliadoPension();

    String getAutorizaDescuento();

    BigDecimal getValorDescuento();

    String getTieneEmbargosVigentes();

    String getDetalleEmbargo();

    String getObservacionesPeriodoCertificado();
}
