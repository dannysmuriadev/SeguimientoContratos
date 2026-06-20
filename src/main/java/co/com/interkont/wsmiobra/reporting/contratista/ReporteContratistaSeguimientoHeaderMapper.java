package co.com.interkont.wsmiobra.reporting.contratista;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaSeguimientoHeaderRow;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/**
 * Mapea cabecera de seguimiento (ratificación e IVA) para generalidades del contrato.
 */
public final class ReporteContratistaSeguimientoHeaderMapper {

    private ReporteContratistaSeguimientoHeaderMapper() {
    }

    public static String numeroRatificacion(ReporteContratistaSeguimientoHeaderRow row) {
        return row != null ? ReportingFormatUtils.txt(row.getNumeroRatificacion()) : ReportingFormatUtils.txt(null);
    }

    public static String valorIva(ReporteContratistaSeguimientoHeaderRow row) {
        return row != null ? ReportingFormatUtils.formatMoneda(row.getValorIva()) : ReportingFormatUtils.txt(null);
    }
}
