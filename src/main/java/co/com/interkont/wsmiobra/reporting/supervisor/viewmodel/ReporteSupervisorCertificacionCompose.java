package co.com.interkont.wsmiobra.reporting.supervisor.viewmodel;

import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorDatosGeneralesRow;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorPilaPeriodoRow;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorSeguimientoRow;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Fuentes BIRT para el bloque «CERTIFICACIÓN DE LA SUPERVISIÓN».
 */
@Getter
@AllArgsConstructor
public class ReporteSupervisorCertificacionCompose {

    private final String codigoReporte;
    private final ReporteSupervisorDatosGeneralesRow datosGenerales;
    private final ReporteSupervisorSeguimientoRow seguimiento;
    private final ReporteSupervisorPilaPeriodoRow pilaPeriodo;
}
