package co.com.interkont.wsmiobra.reporting.contratista;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaTerminacionAnticipadaRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.TerminacionAnticipada;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea terminación anticipada. */
public final class ReporteContratistaTerminacionAnticipadaMapper {

    private ReporteContratistaTerminacionAnticipadaMapper() {
    }

    public static TerminacionAnticipada toTerminacionAnticipada(ReporteContratistaTerminacionAnticipadaRow row) {
        if (row == null) {
            return new TerminacionAnticipada(ReportingFormatUtils.txt(null));
        }
        String nota = "Suscripción: " + ReportingFormatUtils.formatFecha(row.getDatefechasuscripcionterminacion())
                + "; Terminación: " + ReportingFormatUtils.formatFecha(row.getDatefechaterminacionanticipada())
                + "; Valor ejecutado: " + ReportingFormatUtils.formatMoneda(row.getNumvalorejecutadoterminacion());
        return new TerminacionAnticipada(nota);
    }
}
