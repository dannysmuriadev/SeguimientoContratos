package co.com.interkont.wsmiobra.reporting.supervisor;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorItemsCheckRow;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.CertificacionSupervisor;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.FilaItemCertificacion;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea ítems de certificación del supervisor. */
public final class ReporteSupervisorItemsCheckMapper {

    private ReporteSupervisorItemsCheckMapper() {
    }

    public static CertificacionSupervisor toCertificacionSupervisor(
            String codigoReporte, List<ReporteSupervisorItemsCheckRow> rows) {
        List<FilaItemCertificacion> items;
        if (rows == null || rows.isEmpty()) {
            items = Collections.emptyList();
        } else {
            items = rows.stream()
                    .map(r -> new FilaItemCertificacion(ReportingFormatUtils.txt(r.getItem())))
                    .collect(Collectors.toList());
        }
        return new CertificacionSupervisor(
                ReportingFormatUtils.txt(codigoReporte),
                items);
    }
}
