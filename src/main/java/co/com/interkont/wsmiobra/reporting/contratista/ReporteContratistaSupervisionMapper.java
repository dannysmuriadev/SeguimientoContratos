package co.com.interkont.wsmiobra.reporting.contratista;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaSupervisionRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.FilaSupervision;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.Supervision;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea supervisores del contrato. */
public final class ReporteContratistaSupervisionMapper {

    private ReporteContratistaSupervisionMapper() {
    }

    public static FilaSupervision toFila(ReporteContratistaSupervisionRow row) {
        if (row == null) {
            return emptyFila();
        }
        return new FilaSupervision(
                ReportingFormatUtils.txt("Supervisor"),
                ReportingFormatUtils.txt(row.getCargo()),
                ReportingFormatUtils.txt(row.getSupervisor()),
                ReportingFormatUtils.txt(row.getDatefecinicio()),
                ReportingFormatUtils.txt(row.getDatefecfin()));
    }

    public static Supervision toSupervision(List<ReporteContratistaSupervisionRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new Supervision(Collections.singletonList(emptyFila()));
        }
        return new Supervision(rows.stream().map(ReporteContratistaSupervisionMapper::toFila).collect(Collectors.toList()));
    }

    private static FilaSupervision emptyFila() {
        return new FilaSupervision(
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null));
    }
}
