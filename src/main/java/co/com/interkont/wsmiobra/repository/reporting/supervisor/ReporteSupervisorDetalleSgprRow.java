package co.com.interkont.wsmiobra.repository.reporting.supervisor;

import java.math.BigDecimal;

/** Proyección dataset BIRT {@code Detalle_SGPR}. */
public interface ReporteSupervisorDetalleSgprRow {

    String getBpinCode();

    String getBpinDescription();

    BigDecimal getObligatedValue();
}
