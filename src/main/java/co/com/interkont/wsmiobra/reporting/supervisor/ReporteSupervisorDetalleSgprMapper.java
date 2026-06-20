package co.com.interkont.wsmiobra.reporting.supervisor;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorDetalleSgprRow;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.CodigoBpinObligar;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.FilaBpinObligar;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea detalle SPGR (código BPIN). */
public final class ReporteSupervisorDetalleSgprMapper {

    private ReporteSupervisorDetalleSgprMapper() {
    }

    public static CodigoBpinObligar toCodigoBpinObligar(List<ReporteSupervisorDetalleSgprRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new CodigoBpinObligar(Collections.emptyList());
        }
        return new CodigoBpinObligar(rows.stream()
                .map(ReporteSupervisorDetalleSgprMapper::toFila)
                .collect(Collectors.toList()));
    }

    private static FilaBpinObligar toFila(ReporteSupervisorDetalleSgprRow row) {
        return new FilaBpinObligar(
                ReportingFormatUtils.txt(row.getBpinCode()),
                ReportingFormatUtils.txt(row.getBpinDescription()),
                ReportingFormatUtils.formatMoneda(row.getObligatedValue()));
    }
}
