package co.com.interkont.wsmiobra.reporting.supervisor;

import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorComentariosRow;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.ObservacionesPago;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea observaciones finales del supervisor. */
public final class ReporteSupervisorObservacionesMapper {

    private ReporteSupervisorObservacionesMapper() {
    }

    public static ObservacionesPago toObservacionesPago(ReporteSupervisorComentariosRow row) {
        if (row == null) {
            return new ObservacionesPago(ReportingFormatUtils.txt(null));
        }
        return new ObservacionesPago(ReportingFormatUtils.txt(row.getComentariosFinales()));
    }
}
