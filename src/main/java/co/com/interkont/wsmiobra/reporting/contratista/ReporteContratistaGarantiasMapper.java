package co.com.interkont.wsmiobra.reporting.contratista;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaGarantiasRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.FilaGarantia;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.Garantias;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea pólizas / garantías. */
public final class ReporteContratistaGarantiasMapper {

    private ReporteContratistaGarantiasMapper() {
    }

    public static FilaGarantia toFila(ReporteContratistaGarantiasRow row) {
        if (row == null) {
            return emptyFila();
        }
        return new FilaGarantia(
                ReportingFormatUtils.txt(row.getInstrumentoAmparo()),
                ReportingFormatUtils.txt(row.getTipoPoliza()),
                ReportingFormatUtils.txt(row.getNumeroPoliza()),
                ReportingFormatUtils.txt(row.getAseguradora()),
                ReportingFormatUtils.formatFecha(row.getDatefechaexpedicion()),
                ReportingFormatUtils.formatFecha(row.getDatefechainiciovigencia()),
                ReportingFormatUtils.formatFecha(row.getDatefechavecimiento()),
                ReportingFormatUtils.formatMoneda(row.getNumvalorasegurado()),
                ReportingFormatUtils.formatFecha(row.getDatefechaaprobacion()));
    }

    public static Garantias toGarantias(List<ReporteContratistaGarantiasRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new Garantias(Collections.singletonList(emptyFila()));
        }
        return new Garantias(rows.stream().map(ReporteContratistaGarantiasMapper::toFila).collect(Collectors.toList()));
    }

    private static FilaGarantia emptyFila() {
        return new FilaGarantia(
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
}
