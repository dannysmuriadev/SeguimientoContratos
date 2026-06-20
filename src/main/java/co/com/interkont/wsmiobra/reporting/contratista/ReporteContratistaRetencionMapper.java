package co.com.interkont.wsmiobra.reporting.contratista;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaRetencionRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.DeclaracionJuramentada;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.Deducciones;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.InformacionDependientes;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.Observaciones;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea retención, deducciones y dependientes. */
public final class ReporteContratistaRetencionMapper {

    private static final String TEXTO_LEYES =
            "Con el fin de dar cumplimiento a las disposiciones establecidas en la Ley 1819 de 2016, "
                    + "el Decreto 0099 de 2013, el Decreto 2250 de 2017 y el artículo 387 del "
                    + "Estatuto Tributario, declaro bajo la gravedad de juramento que:";

    private ReporteContratistaRetencionMapper() {
    }

    public static DeclaracionJuramentada toDeclaracionJuramentada(ReporteContratistaRetencionRow row) {
        return new DeclaracionJuramentada(TEXTO_LEYES, row != null && si(row.getIngresosSuperaUvt()));
    }

    public static Deducciones toDeducciones(ReporteContratistaRetencionRow row) {
        if (row == null) {
            return new Deducciones(false, false, false, false);
        }
        return new Deducciones(
                si(row.getTieneSoporteAfc()),
                si(row.getTieneSoportePensionVoluntaria()),
                si(row.getTieneSoporteInteresesVivienda()),
                si(row.getTieneSoporteMedicinaPrepagada()));
    }

    public static InformacionDependientes toInformacionDependientes(ReporteContratistaRetencionRow row) {
        if (row == null) {
            return new InformacionDependientes(false, false, false, false, false);
        }
        return new InformacionDependientes(
                si(row.getHijosMenores18()),
                si(row.getHijos18A23()),
                si(row.getHijosDiscapacitados()),
                si(row.getConyugueACargo()),
                si(row.getPadresHermanosACargo()));
    }

    public static Observaciones toObservaciones(ReporteContratistaRetencionRow row) {
        return new Observaciones(row != null
                ? ReportingFormatUtils.txt(row.getObservaciones())
                : ReportingFormatUtils.txt(null));
    }

    private static boolean si(String value) {
        return value != null && value.trim().equalsIgnoreCase("SI");
    }
}
