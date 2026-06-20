package co.com.interkont.wsmiobra.reporting.supervisor;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorAprobacionApoyosRow;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.FilaApoyo;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.ValidacionesApoyoSupervision;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea validaciones de apoyo aprobados. */
public final class ReporteSupervisorAprobacionApoyosMapper {

    private ReporteSupervisorAprobacionApoyosMapper() {
    }

    public static ValidacionesApoyoSupervision toValidacionesApoyoSupervision(
            List<ReporteSupervisorAprobacionApoyosRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new ValidacionesApoyoSupervision(Collections.emptyList());
        }
        return new ValidacionesApoyoSupervision(rows.stream()
                .map(r -> new FilaApoyo(ReportingFormatUtils.txt(r.getApoyo())))
                .collect(Collectors.toList()));
    }
}
