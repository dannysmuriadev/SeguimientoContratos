package co.com.interkont.wsmiobra.reporting.supervisor;

import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorCertificacionCompose;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.CertificacionSupervision;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorDatosGeneralesRow;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorPilaPeriodoRow;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorSeguimientoRow;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;
import co.com.interkont.wsmiobra.reporting.MontoEnLetrasEs;

/** Mapea certificación de supervisión (BIRT bloque I). */
public final class ReporteSupervisorCertificacionMapper {

    private ReporteSupervisorCertificacionMapper() {
    }

    public static CertificacionSupervision toCertificacionSupervision(ReporteSupervisorCertificacionCompose compose) {
        ReporteSupervisorDatosGeneralesRow dg = compose.getDatosGenerales();
        ReporteSupervisorSeguimientoRow seg = compose.getSeguimiento();
        ReporteSupervisorPilaPeriodoRow pila = compose.getPilaPeriodo();

        String valorLetras = seg != null && seg.getValorPago() != null
                ? capitalize(MontoEnLetrasEs.convert(seg.getValorPago())) + " moneda legal"
                : ReportingFormatUtils.txt(null);

        String periodoCotizado = seg != null
                ? ReportingFormatUtils.concatFechas(seg.getFechaInicioPeriodo(), seg.getFechaFinPeriodo())
                : ReportingFormatUtils.txt(null);

        String unidadEjecutora = seg != null && seg.getUnitExecutor() != null
                ? ReportingFormatUtils.txt(seg.getUnitExecutor())
                : ReportingFormatUtils.txt(null);

        return new CertificacionSupervision(
                ReportingFormatUtils.formatFecha(dg != null ? dg.getFechaActual() : null),
                unidadEjecutora,
                ReportingFormatUtils.txt(dg != null ? dg.getNumeroContrato() : null),
                ReportingFormatUtils.noAplica(seg != null ? seg.getNumeroRatificacion() : null),
                ReportingFormatUtils.tipoContratistaEtiqueta(
                        dg != null ? dg.getIdTipoContratista() : null),
                ReportingFormatUtils.txt(dg != null ? dg.getTipoContrato() : null),
                ReportingFormatUtils.txt(dg != null ? dg.getContratista() : null),
                ReportingFormatUtils.txt(dg != null ? dg.getIdentifContratista() : null),
                ReportingFormatUtils.txt(dg != null ? dg.getRepresentanteLegal() : null),
                ReportingFormatUtils.txt(dg != null ? dg.getIdentifRepresentante() : null),
                ReportingFormatUtils.formatFecha(dg != null ? dg.getFechaTerminacionActual() : null),
                ReportingFormatUtils.formatMoneda(dg != null ? dg.getValorContrato() : null),
                ReportingFormatUtils.txt(seg != null ? seg.getIdTipoPago() : null),
                ReportingFormatUtils.txt(seg != null ? seg.getPeriodoInformado() : null),
                ReportingFormatUtils.txt(compose.getCodigoReporte()),
                ReportingFormatUtils.txt(seg != null ? seg.getNumeroFactura() : null),
                ReportingFormatUtils.formatFecha(seg != null ? seg.getFechaFactura() : null),
                ReportingFormatUtils.formatMoneda(seg != null ? seg.getValorIva() : null),
                ReportingFormatUtils.formatMoneda(seg != null ? seg.getValorPago() : null),
                valorLetras,
                ReportingFormatUtils.txt(dg != null ? dg.getNumeroCuentaBancaria() : null),
                ReportingFormatUtils.txt(dg != null ? dg.getTipoCuentaBancaria() : null),
                ReportingFormatUtils.txt(dg != null ? dg.getNombreBanco() : null),
                pila != null ? ReportingFormatUtils.formatMoneda(pila.getValorHonorarios()) : ReportingFormatUtils.txt(null),
                pila != null ? ReportingFormatUtils.formatMoneda(pila.getValorCotizado()) : ReportingFormatUtils.txt(null),
                periodoCotizado,
                pila != null ? ReportingFormatUtils.txt(pila.getNivelRiesgoArl()) : ReportingFormatUtils.txt(null));
    }

    private static String capitalize(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }
}
