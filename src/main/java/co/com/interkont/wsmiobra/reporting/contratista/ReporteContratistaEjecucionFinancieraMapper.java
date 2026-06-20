package co.com.interkont.wsmiobra.reporting.contratista;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaEjecucionFinancieraRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.EjecucionFinanciera;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.FilaEjecucionFinanciera;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea ejecución financiera del contrato. */
public final class ReporteContratistaEjecucionFinancieraMapper {

    private ReporteContratistaEjecucionFinancieraMapper() {
    }

    public static FilaEjecucionFinanciera toFila(ReporteContratistaEjecucionFinancieraRow row) {
        if (row == null) {
            return emptyFila();
        }
        return new FilaEjecucionFinanciera(
                ReportingFormatUtils.formatFecha(row.getFechaCorte()),
                ReportingFormatUtils.txt(row.getNumeroFactura()),
                ReportingFormatUtils.formatMoneda(row.getValorCobrado()),
                ReportingFormatUtils.formatMoneda(row.getAcumulado()),
                ReportingFormatUtils.formatMoneda(row.getSaldoPendiente()),
                formatPct(row.getPorcentajeAcumulado()),
                formatPct(row.getPorcentajeSaldoPendiente()),
                row.getDiasEjecutados() != null ? String.valueOf(row.getDiasEjecutados()) : ReportingFormatUtils.txt(null),
                formatPct(row.getPorcentajeEjecutado()),
                ReportingFormatUtils.txt(row.getEjecucionFisica()));
    }

    public static EjecucionFinanciera toEjecucionFinanciera(List<ReporteContratistaEjecucionFinancieraRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new EjecucionFinanciera(Collections.singletonList(emptyFila()));
        }
        return new EjecucionFinanciera(rows.stream()
                .map(ReporteContratistaEjecucionFinancieraMapper::toFila)
                .collect(Collectors.toList()));
    }

    private static String formatPct(java.math.BigDecimal pct) {
        if (pct == null) {
            return ReportingFormatUtils.txt(null);
        }
        return pct.stripTrailingZeros().toPlainString() + "%";
    }

    private static FilaEjecucionFinanciera emptyFila() {
        return new FilaEjecucionFinanciera(
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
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
