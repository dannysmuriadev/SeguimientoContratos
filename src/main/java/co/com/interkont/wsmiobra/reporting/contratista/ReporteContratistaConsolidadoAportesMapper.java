package co.com.interkont.wsmiobra.reporting.contratista;

import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaConsolidadoAportesRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.ConsolidadoAportes;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Agrega planillas en texto cronológico. */
public final class ReporteContratistaConsolidadoAportesMapper {

    private ReporteContratistaConsolidadoAportesMapper() {
    }

    public static ConsolidadoAportes toConsolidadoAportes(List<ReporteContratistaConsolidadoAportesRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new ConsolidadoAportes(ReportingFormatUtils.txt(null));
        }
        String texto = rows.stream()
                .map(r -> {
                    String planilla = r.getNumeroPlanilla() != null ? r.getNumeroPlanilla().trim() : "";
                    String periodo = r.getPeriodo() != null ? r.getPeriodo().trim() : "";
                    if (!planilla.isEmpty() && !periodo.isEmpty()) {
                        return "Planilla " + planilla + " – " + periodo;
                    }
                    if (!planilla.isEmpty()) {
                        return "Planilla " + planilla;
                    }
                    return periodo;
                })
                .filter(s -> !s.isEmpty())
                .collect(Collectors.joining(" – "));
        return new ConsolidadoAportes(ReportingFormatUtils.txt(texto.isEmpty() ? null : texto));
    }
}
