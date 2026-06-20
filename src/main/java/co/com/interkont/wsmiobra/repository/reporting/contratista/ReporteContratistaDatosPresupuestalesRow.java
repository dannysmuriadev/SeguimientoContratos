package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Proyección BIRT {@code Fuentes_financiamiento}. */
public interface ReporteContratistaDatosPresupuestalesRow {

    String getAmparo();

    String getEntidad();

    String getCdp();

    LocalDate getFechaCpd();

    BigDecimal getValorCpd();

    String getRpc();

    LocalDate getFechaRcRp();

    BigDecimal getValorRcRp();
}
