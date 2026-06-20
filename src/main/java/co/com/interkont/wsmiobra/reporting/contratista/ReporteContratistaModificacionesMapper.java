package co.com.interkont.wsmiobra.reporting.contratista;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaModificacionesRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.FilaModificacion;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.Modificaciones;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea modificaciones y suspensiones contractuales. */
public final class ReporteContratistaModificacionesMapper {

    private ReporteContratistaModificacionesMapper() {
    }

    public static FilaModificacion toFila(ReporteContratistaModificacionesRow row) {
        if (row == null) {
            return emptyFila();
        }
        return new FilaModificacion(
                ReportingFormatUtils.txt(row.getTipoMod()),
                ReportingFormatUtils.formatFecha(row.getFechaModf()),
                ReportingFormatUtils.concatFechas(row.getFechaInicio(), row.getFechaFin()),
                ReportingFormatUtils.formatMoneda(row.getValorModf()),
                ReportingFormatUtils.formatFecha(row.getFechareinicio()));
    }

    public static Modificaciones toModificaciones(List<ReporteContratistaModificacionesRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new Modificaciones(Collections.singletonList(emptyFila()));
        }
        return new Modificaciones(rows.stream()
                .map(ReporteContratistaModificacionesMapper::toFila)
                .collect(Collectors.toList()));
    }

    private static FilaModificacion emptyFila() {
        return new FilaModificacion(
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null));
    }
}
