package co.com.interkont.wsmiobra.reporting.contratista;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaApoyoSupervisionRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.ApoyoSupervision;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.FilaApoyoSupervision;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea apoyos a la supervisión. */
public final class ReporteContratistaApoyoSupervisionMapper {

    private ReporteContratistaApoyoSupervisionMapper() {
    }

    public static FilaApoyoSupervision toFila(ReporteContratistaApoyoSupervisionRow row) {
        if (row == null) {
            return emptyFila();
        }
        return new FilaApoyoSupervision(
                ReportingFormatUtils.txt(row.getTipoApoyo()),
                ReportingFormatUtils.txt(row.getSupervisor()),
                ReportingFormatUtils.txt(row.getDatefecinicio()),
                ReportingFormatUtils.txt(row.getDatefecfin()));
    }

    public static ApoyoSupervision toApoyoSupervision(List<ReporteContratistaApoyoSupervisionRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new ApoyoSupervision(Collections.singletonList(emptyFila()));
        }
        return new ApoyoSupervision(rows.stream()
                .map(ReporteContratistaApoyoSupervisionMapper::toFila)
                .collect(Collectors.toList()));
    }

    private static FilaApoyoSupervision emptyFila() {
        return new FilaApoyoSupervision(
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null));
    }
}
