package co.com.interkont.wsmiobra.reporting.contratista;

import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaDocumentosCuentaRow;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaDocumentosEjecucionRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.DocumentosAportados;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Agrega documentos de cuenta y ejecución. */
public final class ReporteContratistaDocumentosAportadosMapper {

    private ReporteContratistaDocumentosAportadosMapper() {
    }

    public static DocumentosAportados toDocumentosAportados(
            List<ReporteContratistaDocumentosCuentaRow> cuenta,
            List<ReporteContratistaDocumentosEjecucionRow> ejecucion) {
        String soportes = joinDocs(cuenta != null
                ? cuenta.stream().map(ReporteContratistaDocumentosCuentaRow::getDocCuenta).collect(Collectors.toList())
                : null);
        String ejec = joinDocs(ejecucion != null
                ? ejecucion.stream().map(ReporteContratistaDocumentosEjecucionRow::getDocCuenta)
                        .collect(Collectors.toList())
                : null);
        return new DocumentosAportados(
                ReportingFormatUtils.txt(soportes.isEmpty() ? null : soportes),
                ReportingFormatUtils.txt(ejec.isEmpty() ? null : ejec));
    }

    private static String joinDocs(List<String> docs) {
        if (docs == null || docs.isEmpty()) {
            return "";
        }
        return docs.stream()
                .filter(d -> d != null && !d.trim().isEmpty())
                .collect(Collectors.joining(", "));
    }
}
