package co.com.interkont.wsmiobra.reporting.contratista;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaObligacionesEjecutadasRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.FilaObligacionEjecutada;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.ObligacionesEjecutadas;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea obligaciones ejecutadas del periodo. */
public final class ReporteContratistaObligacionesEjecutadasMapper {

    private ReporteContratistaObligacionesEjecutadasMapper() {
    }

    public static FilaObligacionEjecutada toFila(ReporteContratistaObligacionesEjecutadasRow row) {
        if (row == null) {
            return emptyFila();
        }
        return new FilaObligacionEjecutada(
                row.getNOblicacion() != null ? String.valueOf(row.getNOblicacion()) : ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(row.getObligacion()),
                ReportingFormatUtils.txt(row.getActividad()),
                ReportingFormatUtils.txt(row.getSoporte()));
    }

    public static ObligacionesEjecutadas toObligacionesEjecutadas(List<ReporteContratistaObligacionesEjecutadasRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new ObligacionesEjecutadas(Collections.singletonList(emptyFila()));
        }
        return new ObligacionesEjecutadas(rows.stream()
                .map(ReporteContratistaObligacionesEjecutadasMapper::toFila)
                .collect(Collectors.toList()));
    }

    private static FilaObligacionEjecutada emptyFila() {
        return new FilaObligacionEjecutada(
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null));
    }
}
