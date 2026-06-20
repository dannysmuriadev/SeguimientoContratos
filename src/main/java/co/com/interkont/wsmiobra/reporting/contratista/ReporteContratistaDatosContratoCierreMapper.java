package co.com.interkont.wsmiobra.reporting.contratista;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaDatosContratoCierreRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.DatosContratoCierre;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea datos de cierre del contrato. */
public final class ReporteContratistaDatosContratoCierreMapper {

    private ReporteContratistaDatosContratoCierreMapper() {
    }

    public static DatosContratoCierre toDatosContratoCierre(ReporteContratistaDatosContratoCierreRow row) {
        if (row == null) {
            return new DatosContratoCierre(
                    ReportingFormatUtils.txt(null),
                    ReportingFormatUtils.txt(null));
        }
        return new DatosContratoCierre(
                ReportingFormatUtils.formatFecha(row.getFechaTerminacionFinal()),
                ReportingFormatUtils.formatMoneda(row.getValorFinalContrato()));
    }
}
