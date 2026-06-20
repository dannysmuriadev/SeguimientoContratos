package co.com.interkont.wsmiobra.reporting.contratista;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaCertificacionesPersonaJuridicaRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.CertificacionesPersonaJuridica;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.FilaCertificacionJuridica;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea certificaciones persona jurídica. */
public final class ReporteContratistaCertificacionesPersonaJuridicaMapper {

    private ReporteContratistaCertificacionesPersonaJuridicaMapper() {
    }

    public static FilaCertificacionJuridica toFila(ReporteContratistaCertificacionesPersonaJuridicaRow row) {
        if (row == null) {
            return emptyFila();
        }
        return new FilaCertificacionJuridica(
                ReportingFormatUtils.txt(row.getPeriodo()),
                formatFechaCert(row.getFechaCertificacion()),
                ReportingFormatUtils.txt(row.getQuienExpide()),
                ReportingFormatUtils.txt(row.getNumeroIdentificacionExpide()),
                ReportingFormatUtils.txt(row.getTarjetaProfesional()));
    }

    public static CertificacionesPersonaJuridica toCertificaciones(
            List<ReporteContratistaCertificacionesPersonaJuridicaRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new CertificacionesPersonaJuridica(Collections.singletonList(emptyFila()));
        }
        return new CertificacionesPersonaJuridica(rows.stream()
                .map(ReporteContratistaCertificacionesPersonaJuridicaMapper::toFila)
                .collect(Collectors.toList()));
    }

    private static String formatFechaCert(LocalDateTime fecha) {
        if (fecha == null) {
            return ReportingFormatUtils.txt(null);
        }
        LocalDate d = fecha.atZone(ZoneId.systemDefault()).toLocalDate();
        return ReportingFormatUtils.formatFecha(d);
    }

    private static FilaCertificacionJuridica emptyFila() {
        return new FilaCertificacionJuridica(
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null));
    }
}
