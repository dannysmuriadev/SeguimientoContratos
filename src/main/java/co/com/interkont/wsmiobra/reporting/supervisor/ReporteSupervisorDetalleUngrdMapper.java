package co.com.interkont.wsmiobra.reporting.supervisor;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorDetalleUngrdRow;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.CodigoRubroObligar;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.FilaRubroObligar;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea detalle UNGRD (código de rubro). */
public final class ReporteSupervisorDetalleUngrdMapper {

    private ReporteSupervisorDetalleUngrdMapper() {
    }

    public static CodigoRubroObligar toCodigoRubroObligar(List<ReporteSupervisorDetalleUngrdRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new CodigoRubroObligar(Collections.emptyList());
        }
        return new CodigoRubroObligar(rows.stream()
                .map(ReporteSupervisorDetalleUngrdMapper::toFila)
                .collect(Collectors.toList()));
    }

    private static FilaRubroObligar toFila(ReporteSupervisorDetalleUngrdRow row) {
        return new FilaRubroObligar(
                ReportingFormatUtils.txt(row.getIdPosicion()),
                ReportingFormatUtils.txt(row.getPosicion()),
                ReportingFormatUtils.txt(row.getIdPresupuestal()),
                ReportingFormatUtils.txt(row.getUsoPresupuestal()),
                ReportingFormatUtils.formatMoneda(row.getObligatedValue()));
    }
}
