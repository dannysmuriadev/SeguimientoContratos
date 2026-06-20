package co.com.interkont.wsmiobra.repository.reporting.contratista;

/** Proyección BIRT {@code Retencion}. */
public interface ReporteContratistaRetencionRow {

    String getIngresosSuperaUvt();

    String getTieneSoporteAfc();

    String getTieneSoportePensionVoluntaria();

    String getTieneSoporteInteresesVivienda();

    String getTieneSoporteMedicinaPrepagada();

    String getHijosMenores18();

    String getHijos18A23();

    String getHijosDiscapacitados();

    String getConyugueACargo();

    String getPadresHermanosACargo();

    String getObservaciones();
}
