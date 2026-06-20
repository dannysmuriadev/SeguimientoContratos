package co.com.interkont.wsmiobra.reporting.contratista;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaLugarEjecucionRow;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/**
 * Mapea {@link ReporteContratistaLugarEjecucionRow} al campo lugar de ejecución del PDF.
 */
public final class ReporteContratistaLugarEjecucionMapper {

    private ReporteContratistaLugarEjecucionMapper() {
    }

    public static String lugarEjecucion(ReporteContratistaLugarEjecucionRow row) {
        return row != null ? ReportingFormatUtils.txt(row.getLugarEjecucion()) : ReportingFormatUtils.txt(null);
    }
}
