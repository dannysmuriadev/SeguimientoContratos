package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.math.BigDecimal;

/** Proyección dataset BIRT {@code Detalle_UNGRD}. */
public interface ReporteSupervisorDetalleUngrdRow {

    String getIdPosicion();

    String getPosicion();

    String getIdPresupuestal();

    String getUsoPresupuestal();

    BigDecimal getObligatedValue();
}
