package co.com.interkont.wsmiobra.reporting.supervisor;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorLugarEjecucionRow;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.FilaLugar;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.LugarEjecucionInversion;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea lugar de ejecución y porcentaje de inversión. */
public final class ReporteSupervisorLugarEjecucionMapper {

    private ReporteSupervisorLugarEjecucionMapper() {
    }

    public static LugarEjecucionInversion toLugarEjecucionInversion(List<ReporteSupervisorLugarEjecucionRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new LugarEjecucionInversion(Collections.emptyList());
        }
        List<FilaLugar> filas = rows.stream()
                .map(ReporteSupervisorLugarEjecucionMapper::toFila)
                .collect(Collectors.toList());
        return new LugarEjecucionInversion(filas);
    }

    private static FilaLugar toFila(ReporteSupervisorLugarEjecucionRow row) {
        return new FilaLugar(
                ReportingFormatUtils.txt(row.getLugarEjecucion()),
                row.getPorcentajeInversion() != null
                        ? row.getPorcentajeInversion().toPlainString() + "%"
                        : ReportingFormatUtils.txt(null));
    }
}
