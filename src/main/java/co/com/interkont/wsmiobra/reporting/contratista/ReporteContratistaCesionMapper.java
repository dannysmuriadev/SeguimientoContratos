package co.com.interkont.wsmiobra.reporting.contratista;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaCesionRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.Cesion;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.FilaCesion;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea cesiones contractuales. */
public final class ReporteContratistaCesionMapper {

    private ReporteContratistaCesionMapper() {
    }

    public static FilaCesion toFila(ReporteContratistaCesionRow row) {
        if (row == null) {
            return emptyFila();
        }
        return new FilaCesion(
                ReportingFormatUtils.txt(row.getStrtipocesion()),
                ReportingFormatUtils.txt(row.getStrnombrecedente()),
                ReportingFormatUtils.txt(row.getStridentificacioncedente()),
                ReportingFormatUtils.txt(row.getStrnombrecesionarioecon()),
                ReportingFormatUtils.txt(row.getStridentificacioncesionarioecon()));
    }

    public static Cesion toCesion(List<ReporteContratistaCesionRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new Cesion(Collections.singletonList(emptyFila()));
        }
        return new Cesion(rows.stream().map(ReporteContratistaCesionMapper::toFila).collect(Collectors.toList()));
    }

    private static FilaCesion emptyFila() {
        return new FilaCesion(
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null),
                ReportingFormatUtils.txt(null));
    }
}
