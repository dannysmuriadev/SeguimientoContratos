package co.com.interkont.wsmiobra.reporting.supervisor;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorModificacionesRow;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.FilaModificacion;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.Modificaciones;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea modificaciones y suspensiones contractuales (supervisor). */
public final class ReporteSupervisorModificacionesMapper {

    private ReporteSupervisorModificacionesMapper() {
    }

    public static Modificaciones toModificaciones(List<ReporteSupervisorModificacionesRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new Modificaciones(Collections.emptyList());
        }
        return new Modificaciones(rows.stream()
                .map(ReporteSupervisorModificacionesMapper::toFila)
                .collect(Collectors.toList()));
    }

    private static FilaModificacion toFila(ReporteSupervisorModificacionesRow row) {
        return new FilaModificacion(
                ReportingFormatUtils.txt(row.getTipoMod()),
                ReportingFormatUtils.formatFecha(row.getFechaModf()),
                ReportingFormatUtils.concatFechas(row.getFechaInicio(), row.getFechaFin()),
                ReportingFormatUtils.formatMoneda(row.getValorModf()),
                ReportingFormatUtils.formatFecha(row.getFechareinicio()));
    }
}
