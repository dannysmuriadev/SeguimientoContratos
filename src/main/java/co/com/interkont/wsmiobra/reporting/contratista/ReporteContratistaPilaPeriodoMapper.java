package co.com.interkont.wsmiobra.reporting.contratista;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaPilaPeriodoRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.ObligacionesSeguridadSocial;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/**
 * Mapea {@link ReporteContratistaPilaPeriodoRow} a honorarios/cotizaciones del periodo (generalidades y PILA).
 */
public final class ReporteContratistaPilaPeriodoMapper {

    private ReporteContratistaPilaPeriodoMapper() {
    }

    public static String valorHonorariosSinIva(ReporteContratistaPilaPeriodoRow row) {
        return row != null ? ReportingFormatUtils.formatMoneda(row.getValorHonorarios()) : ReportingFormatUtils.txt(null);
    }

    public static String nivelRiesgoArl(ReporteContratistaPilaPeriodoRow row) {
        return row != null ? ReportingFormatUtils.txt(row.getNivelRiesgoArl()) : ReportingFormatUtils.txt(null);
    }

    public static String cotizaPension(ReporteContratistaPilaPeriodoRow row) {
        return row != null ? ReportingFormatUtils.siNoString(row.getCotizaPension()) : ReportingFormatUtils.txt(null);
    }

    public static String valorCotizarPeriodo(ReporteContratistaPilaPeriodoRow row) {
        return row != null ? ReportingFormatUtils.formatMoneda(row.getTotalACotizar()) : ReportingFormatUtils.txt(null);
    }

    public static String diferenciaPeriodo(ReporteContratistaPilaPeriodoRow row) {
        return row != null ? ReportingFormatUtils.formatMoneda(row.getDiferencia()) : ReportingFormatUtils.txt(null);
    }

    public static String valorTotalCotizado(ReporteContratistaPilaPeriodoRow row) {
        return row != null ? ReportingFormatUtils.formatMoneda(row.getValorCotizado()) : ReportingFormatUtils.txt(null);
    }

    public static ObligacionesSeguridadSocial toObligacionesSeguridadSocial(
            ReporteContratistaPilaPeriodoRow row,
            String valorTotalCotizarContrato,
            String diferenciaContrato) {
        return new ObligacionesSeguridadSocial(
                nivelRiesgoArl(row),
                cotizaPension(row),
                valorHonorariosSinIva(row),
                valorCotizarPeriodo(row),
                diferenciaPeriodo(row),
                ReportingFormatUtils.txt(valorTotalCotizarContrato),
                valorTotalCotizado(row),
                ReportingFormatUtils.txt(diferenciaContrato));
    }
}
