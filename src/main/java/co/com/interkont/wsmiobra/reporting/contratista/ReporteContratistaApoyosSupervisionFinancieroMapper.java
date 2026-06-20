package co.com.interkont.wsmiobra.reporting.contratista;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaApoyosSupervisionFinancieroRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.ApoyosSupervisionFinanciero;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.FilaApoyoSupervisionFinanciero;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea apoyos ejercidos (supervisión financiera). */
public final class ReporteContratistaApoyosSupervisionFinancieroMapper {

    private ReporteContratistaApoyosSupervisionFinancieroMapper() {
    }

    public static FilaApoyoSupervisionFinanciero toFila(ReporteContratistaApoyosSupervisionFinancieroRow row) {
        if (row == null) {
            return emptyFila();
        }
        return new FilaApoyoSupervisionFinanciero(
                ReportingFormatUtils.txt(row.getNumeroContrato()),
                ReportingFormatUtils.txt(row.getNombreContratista()),
                ReportingFormatUtils.formatMoneda(row.getValor()),
                ReportingFormatUtils.txt(row.getEstado()),
                formatPct(row.getPorcentajeEjecucionFisica()),
                formatPct(row.getPorcentajeEjecucionFinanciera()),
                ReportingFormatUtils.txt(row.getObservaciones()));
    }

    public static ApoyosSupervisionFinanciero toApoyosSupervisionFinanciero(
            List<ReporteContratistaApoyosSupervisionFinancieroRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new ApoyosSupervisionFinanciero(Collections.singletonList(emptyFila()));
        }
        return new ApoyosSupervisionFinanciero(rows.stream()
                .map(ReporteContratistaApoyosSupervisionFinancieroMapper::toFila)
                .collect(Collectors.toList()));
    }

    private static String formatPct(BigDecimal pct) {
        if (pct == null) {
            return ReportingFormatUtils.txt(null);
        }
        return pct.stripTrailingZeros().toPlainString() + "%";
    }

    private static FilaApoyoSupervisionFinanciero emptyFila() {
        return new FilaApoyoSupervisionFinanciero(
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null));
    }
}
