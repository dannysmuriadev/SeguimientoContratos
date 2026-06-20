package co.com.interkont.wsmiobra.reporting.supervisor;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorFormasPagoModRow;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.FilaFormaPago;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel.FormasPagoModificacion;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea formas de pago por modificación. */
public final class ReporteSupervisorFormasPagoModMapper {

    private ReporteSupervisorFormasPagoModMapper() {
    }

    public static FormasPagoModificacion toFormasPagoModificacion(List<ReporteSupervisorFormasPagoModRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return new FormasPagoModificacion(Collections.emptyList());
        }
        return new FormasPagoModificacion(rows.stream()
                .map(ReporteSupervisorFormasPagoModMapper::toFila)
                .collect(Collectors.toList()));
    }

    private static FilaFormaPago toFila(ReporteSupervisorFormasPagoModRow row) {
        return new FilaFormaPago(
                ReportingFormatUtils.txt(row.getFormaPago()),
                ReportingFormatUtils.formatFecha(row.getFechaModf()),
                ReportingFormatUtils.txt(row.getDescripcion()));
    }
}
