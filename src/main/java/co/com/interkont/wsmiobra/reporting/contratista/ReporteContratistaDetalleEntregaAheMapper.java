package co.com.interkont.wsmiobra.reporting.contratista;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaDetalleEntregaAheRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.AnalisisEjecucion;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.DetalleEntregaAhe;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.FilaEntregaAhe;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea detalle entrega AHE y análisis de ejecución. */
public final class ReporteContratistaDetalleEntregaAheMapper {

    private ReporteContratistaDetalleEntregaAheMapper() {
    }

    public static FilaEntregaAhe toFila(ReporteContratistaDetalleEntregaAheRow row) {
        if (row == null) {
            return emptyFila();
        }
        return new FilaEntregaAhe(
                ReportingFormatUtils.txt(row.getMunicipio()),
                formatQty(row.getKitAlimentario()),
                formatQty(row.getKitAseo()),
                formatQty(row.getKitCocina()),
                formatQty(row.getHamacas()),
                formatQty(row.getSabanas()),
                formatQty(row.getToldillos()));
    }

    public static DetalleEntregaAhe toDetalleEntregaAhe(List<ReporteContratistaDetalleEntregaAheRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new DetalleEntregaAhe(Collections.singletonList(emptyFila()));
        }
        return new DetalleEntregaAhe(rows.stream()
                .map(ReporteContratistaDetalleEntregaAheMapper::toFila)
                .collect(Collectors.toList()));
    }

    public static AnalisisEjecucion toAnalisisEjecucion(List<ReporteContratistaDetalleEntregaAheRow> rows) {
        String texto = ReportingFormatUtils.txt(null);
        if (rows != null && !rows.isEmpty() && rows.get(0) != null) {
            texto = ReportingFormatUtils.txt(rows.get(0).getAnalisisEjecucion());
        }
        return new AnalisisEjecucion(texto);
    }

    private static String formatQty(Integer qty) {
        return qty != null ? String.valueOf(qty) : ReportingFormatUtils.txt(null);
    }

    private static FilaEntregaAhe emptyFila() {
        return new FilaEntregaAhe(
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null));
    }
}
