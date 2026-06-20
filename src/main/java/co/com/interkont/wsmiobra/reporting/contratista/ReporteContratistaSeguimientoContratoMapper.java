package co.com.interkont.wsmiobra.reporting.contratista;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaSeguimientoContratoRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.SeguimientoContrato;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;
import co.com.interkont.wsmiobra.reporting.MontoEnLetrasEs;

/** Mapea seguimiento del contrato (periodo, factura, valor en letras). */
public final class ReporteContratistaSeguimientoContratoMapper {

    private ReporteContratistaSeguimientoContratoMapper() {
    }

    public static SeguimientoContrato toSeguimientoContrato(ReporteContratistaSeguimientoContratoRow row) {
        if (row == null) {
            return empty();
        }
        String numeroInforme = row.getNumeroPago() != null && row.getCantidadTotalPagos() != null
                ? row.getNumeroPago() + row.getCantidadTotalPagos()
                : null;
        String valorLetras = row.getValorPago() != null
                ? capitalize(MontoEnLetrasEs.convert(row.getValorPago())) + " moneda legal"
                : ReportingFormatUtils.txt(null);
        return new SeguimientoContrato(
                ReportingFormatUtils.txt(row.getIdTipoPago()),
                ReportingFormatUtils.formatFecha(row.getFechaInicioPeriodo()),
                ReportingFormatUtils.formatFecha(row.getFechaFinPeriodo()),
                ReportingFormatUtils.txt(numeroInforme),
                ReportingFormatUtils.txt(row.getNumeroFactura()),
                ReportingFormatUtils.formatFecha(row.getFechaFactura()),
                ReportingFormatUtils.formatMoneda(row.getValorIva()),
                ReportingFormatUtils.formatMoneda(row.getValorPago()),
                valorLetras);
    }

    private static SeguimientoContrato empty() {
        return new SeguimientoContrato(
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

    private static String capitalize(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }
}
