package co.com.interkont.wsmiobra.reporting.contratista;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaDatosPresupuestalesRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.DatosPresupuestales;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.FilaDatosPresupuestales;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea {@link ReporteContratistaDatosPresupuestalesRow} a filas presupuestales del PDF. */
public final class ReporteContratistaDatosPresupuestalesMapper {

    private ReporteContratistaDatosPresupuestalesMapper() {
    }

    public static FilaDatosPresupuestales toFila(ReporteContratistaDatosPresupuestalesRow row) {
        if (row == null) {
            return emptyFila();
        }
        return new FilaDatosPresupuestales(
                ReportingFormatUtils.txt(row.getAmparo()),
                ReportingFormatUtils.txt(row.getEntidad()),
                ReportingFormatUtils.txt(row.getCdp()),
                ReportingFormatUtils.formatMoneda(row.getValorCpd()),
                ReportingFormatUtils.formatFecha(row.getFechaCpd()),
                ReportingFormatUtils.txt(row.getRpc()),
                ReportingFormatUtils.formatMoneda(row.getValorRcRp()),
                ReportingFormatUtils.formatFecha(row.getFechaRcRp()));
    }

    public static DatosPresupuestales toDatosPresupuestales(List<ReporteContratistaDatosPresupuestalesRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new DatosPresupuestales(Collections.singletonList(emptyFila()));
        }
        List<FilaDatosPresupuestales> filas = rows.stream()
                .map(ReporteContratistaDatosPresupuestalesMapper::toFila)
                .collect(Collectors.toList());
        return new DatosPresupuestales(filas);
    }

    private static FilaDatosPresupuestales emptyFila() {
        return new FilaDatosPresupuestales(
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null));
    }
}
