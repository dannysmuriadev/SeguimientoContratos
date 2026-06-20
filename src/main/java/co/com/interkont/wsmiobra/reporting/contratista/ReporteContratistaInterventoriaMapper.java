package co.com.interkont.wsmiobra.reporting.contratista;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaInterventoriaRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.InterventoriaControlSeguimiento;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea interventoría / control y seguimiento. */
public final class ReporteContratistaInterventoriaMapper {

    private ReporteContratistaInterventoriaMapper() {
    }

    public static InterventoriaControlSeguimiento toInterventoria(ReporteContratistaInterventoriaRow row) {
        if (row == null) {
            return new InterventoriaControlSeguimiento(
                    ReportingFormatUtils.txt(null),
                    ReportingFormatUtils.txt(null),
                    ReportingFormatUtils.txt(null),
                    ReportingFormatUtils.txt(null));
        }
        return new InterventoriaControlSeguimiento(
                ReportingFormatUtils.txt(row.getStrnumcontrato()),
                ReportingFormatUtils.formatFecha(row.getFechaSuscripcion()),
                ReportingFormatUtils.txt(row.getContratista()),
                ReportingFormatUtils.txt(row.getIdentificacion()));
    }
}
