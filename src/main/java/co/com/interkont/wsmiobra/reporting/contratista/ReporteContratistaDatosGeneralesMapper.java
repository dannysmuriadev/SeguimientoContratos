package co.com.interkont.wsmiobra.reporting.contratista;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaDatosGeneralesRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.DatosDelContrato;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/**
 * Mapea {@link ReporteContratistaDatosGeneralesRow} a textos del PDF (generalidades y datos del contrato).
 */
public final class ReporteContratistaDatosGeneralesMapper {

    private ReporteContratistaDatosGeneralesMapper() {
    }

    public static String fechaReporte(ReporteContratistaDatosGeneralesRow row) {
        return row != null ? ReportingFormatUtils.formatFecha(row.getFechaActual()) : ReportingFormatUtils.txt(null);
    }

    public static String numeroContrato(ReporteContratistaDatosGeneralesRow row) {
        return row != null ? ReportingFormatUtils.txt(row.getNumeroContrato()) : ReportingFormatUtils.txt(null);
    }

    public static String tipoContratista(ReporteContratistaDatosGeneralesRow row) {
        return row != null
                ? ReportingFormatUtils.tipoContratistaEtiqueta(row.getIdTipoContratista())
                : ReportingFormatUtils.txt(null);
    }

    public static String tipoContrato(ReporteContratistaDatosGeneralesRow row) {
        return row != null ? ReportingFormatUtils.txt(row.getTipoContrato()) : ReportingFormatUtils.txt(null);
    }

    public static String nombreContratista(ReporteContratistaDatosGeneralesRow row) {
        return row != null ? ReportingFormatUtils.txt(row.getContratista()) : ReportingFormatUtils.txt(null);
    }

    public static String documentoContratista(ReporteContratistaDatosGeneralesRow row) {
        return row != null ? ReportingFormatUtils.txt(row.getIdentifContratista()) : ReportingFormatUtils.txt(null);
    }

    public static String nombreRepresentanteLegal(ReporteContratistaDatosGeneralesRow row) {
        return row != null ? ReportingFormatUtils.txt(row.getRepresentanteLegal()) : ReportingFormatUtils.txt(null);
    }

    public static String documentoRepresentanteLegal(ReporteContratistaDatosGeneralesRow row) {
        return row != null ? ReportingFormatUtils.txt(row.getIdentifRepresentante()) : ReportingFormatUtils.txt(null);
    }

    public static String objetoContrato(ReporteContratistaDatosGeneralesRow row) {
        return row != null ? ReportingFormatUtils.txt(row.getObjetoContrato()) : ReportingFormatUtils.txt(null);
    }

    public static String dependencia(ReporteContratistaDatosGeneralesRow row) {
        return row != null ? ReportingFormatUtils.txt(row.getDependencia()) : ReportingFormatUtils.txt(null);
    }

    public static String contratante(ReporteContratistaDatosGeneralesRow row) {
        return row != null ? ReportingFormatUtils.txt(row.getContratante()) : ReportingFormatUtils.txt(null);
    }

    public static String correoContratista(ReporteContratistaDatosGeneralesRow row) {
        return row != null ? ReportingFormatUtils.txt(row.getCorreoContratista()) : ReportingFormatUtils.txt(null);
    }

    public static DatosDelContrato toDatosDelContrato(ReporteContratistaDatosGeneralesRow row) {
        if (row == null) {
            return new DatosDelContrato(
                    ReportingFormatUtils.txt(null),
                    ReportingFormatUtils.txt(null),
                    ReportingFormatUtils.txt(null),
                    ReportingFormatUtils.txt(null),
                    ReportingFormatUtils.txt(null),
                    ReportingFormatUtils.txt(null));
        }
        return new DatosDelContrato(
                ReportingFormatUtils.formatFecha(row.getFechaSuscripcion()),
                ReportingFormatUtils.formatFecha(row.getFechaInicio()),
                ReportingFormatUtils.formatFecha(row.getFechaTerminacionActual()),
                ReportingFormatUtils.formatMoneda(row.getValorContrato()),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(row.getDescFormaPago()));
    }
}
