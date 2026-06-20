package co.com.interkont.wsmiobra.reporting.supervisor.viewmodel;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import co.com.interkont.wsmiobra.reporting.ReportDataNotFoundException;
import co.com.interkont.wsmiobra.reporting.supervisor.ReporteSupervisorAprobacionApoyosMapper;
import co.com.interkont.wsmiobra.reporting.supervisor.ReporteSupervisorCertificacionMapper;
import co.com.interkont.wsmiobra.reporting.supervisor.ReporteSupervisorDetalleSgprMapper;
import co.com.interkont.wsmiobra.reporting.supervisor.ReporteSupervisorDetalleUngrdMapper;
import co.com.interkont.wsmiobra.reporting.supervisor.ReporteSupervisorFormasPagoModMapper;
import co.com.interkont.wsmiobra.reporting.supervisor.ReporteSupervisorItemsCheckMapper;
import co.com.interkont.wsmiobra.reporting.supervisor.ReporteSupervisorLugarEjecucionMapper;
import co.com.interkont.wsmiobra.reporting.supervisor.ReporteSupervisorModificacionesMapper;
import co.com.interkont.wsmiobra.reporting.supervisor.ReporteSupervisorObservacionesMapper;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorAprobacionApoyosRepository;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorComentariosRepository;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorComentariosRow;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorDatosGeneralesRepository;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorDatosGeneralesRow;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorDetalleSgprRepository;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorDetalleUngrdRepository;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorFormasPagoModRepository;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorItemsCheckRepository;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorLugarEjecucionRepository;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorModificacionesRepository;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorPilaPeriodoRepository;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorPilaPeriodoRow;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorSeguimientoRepository;
import co.com.interkont.wsmiobra.repository.reporting.supervisor.ReporteSupervisorSeguimientoRow;

/**
 * Ensambla {@link ReporteSupervisorViewModel} desde consultas nativas homologadas al BIRT supervisor.
 */
@Component
public class ReporteSupervisorData {

    @Autowired
    private ReporteSupervisorDatosGeneralesRepository datosGeneralesRepository;
    @Autowired
    private ReporteSupervisorSeguimientoRepository seguimientoRepository;
    @Autowired
    private ReporteSupervisorPilaPeriodoRepository pilaPeriodoRepository;
    @Autowired
    private ReporteSupervisorLugarEjecucionRepository lugarEjecucionRepository;
    @Autowired
    private ReporteSupervisorModificacionesRepository modificacionesRepository;
    @Autowired
    private ReporteSupervisorFormasPagoModRepository formasPagoModRepository;
    @Autowired
    private ReporteSupervisorDetalleSgprRepository detalleSgprRepository;
    @Autowired
    private ReporteSupervisorDetalleUngrdRepository detalleUngrdRepository;
    @Autowired
    private ReporteSupervisorAprobacionApoyosRepository aprobacionApoyosRepository;
    @Autowired
    private ReporteSupervisorItemsCheckRepository itemsCheckRepository;
    @Autowired
    private ReporteSupervisorComentariosRepository comentariosRepository;

    public ReporteSupervisorViewModel build(String businessKey) {
        int reportId = parseReportId(businessKey);

        List<ReporteSupervisorDatosGeneralesRow> datosGeneralesRows =
                datosGeneralesRepository.findByReportId(reportId);
        if (datosGeneralesRows.isEmpty()) {
            throw new ReportDataNotFoundException(
                    "No se encontraron datos del reporte para reportId (businessKey) = " + reportId);
        }
        ReporteSupervisorDatosGeneralesRow datosGenerales = datosGeneralesRows.get(0);

        ReporteSupervisorSeguimientoRow seguimiento = firstOrNull(seguimientoRepository.findByReportId(reportId));
        ReporteSupervisorPilaPeriodoRow pilaPeriodo = firstOrNull(pilaPeriodoRepository.findByReportId(reportId));
        ReporteSupervisorComentariosRow comentarios = firstOrNull(comentariosRepository.findByReportId(reportId));

        String codigoReporte = datosGenerales.getCodigoReporte() != null
                ? datosGenerales.getCodigoReporte()
                : (seguimiento != null && seguimiento.getCodigoReporte() != null
                        ? seguimiento.getCodigoReporte()
                        : businessKey);

        ReporteSupervisorCertificacionCompose compose = new ReporteSupervisorCertificacionCompose(
                codigoReporte, datosGenerales, seguimiento, pilaPeriodo);

        return new ReporteSupervisorViewModel.Builder()
                .alimentarCertificacionSupervision(
                        ReporteSupervisorCertificacionMapper.toCertificacionSupervision(compose))
                .alimentarLugarEjecucionInversion(
                        ReporteSupervisorLugarEjecucionMapper.toLugarEjecucionInversion(
                                lugarEjecucionRepository.findByReportId(reportId)))
                .alimentarModificaciones(
                        ReporteSupervisorModificacionesMapper.toModificaciones(
                                modificacionesRepository.findByReportId(reportId, reportId)))
                .alimentarFormasPagoModificacion(
                        ReporteSupervisorFormasPagoModMapper.toFormasPagoModificacion(
                                formasPagoModRepository.findByReportId(reportId, reportId)))
                .alimentarCodigoBpinObligar(
                        ReporteSupervisorDetalleSgprMapper.toCodigoBpinObligar(
                                detalleSgprRepository.findByReportId(reportId)))
                .alimentarCodigoRubroObligar(
                        ReporteSupervisorDetalleUngrdMapper.toCodigoRubroObligar(
                                detalleUngrdRepository.findByReportId(reportId)))
                .alimentarObservacionesPago(
                        ReporteSupervisorObservacionesMapper.toObservacionesPago(comentarios))
                .alimentarValidacionesApoyoSupervision(
                        ReporteSupervisorAprobacionApoyosMapper.toValidacionesApoyoSupervision(
                                aprobacionApoyosRepository.findByReportId(reportId)))
                .alimentarCertificacionSupervisor(
                        ReporteSupervisorItemsCheckMapper.toCertificacionSupervisor(
                                codigoReporte, itemsCheckRepository.findByReportId(reportId)))
                .build();
    }

    private static int parseReportId(String businessKey) {
        if (businessKey == null || businessKey.trim().isEmpty()) {
            throw new ReportDataNotFoundException("businessKey es obligatorio (ID numérico del reporte)");
        }
        try {
            return Integer.parseInt(businessKey.trim());
        } catch (NumberFormatException ex) {
            throw new ReportDataNotFoundException(
                    "businessKey debe ser el ID numérico de payment_tracking_reports: '" + businessKey + "'");
        }
    }

    private static <T> T firstOrNull(List<T> rows) {
        return rows == null || rows.isEmpty() ? null : rows.get(0);
    }
}
