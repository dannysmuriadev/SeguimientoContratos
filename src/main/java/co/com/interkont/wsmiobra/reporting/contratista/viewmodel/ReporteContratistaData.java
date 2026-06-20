package co.com.interkont.wsmiobra.reporting.contratista.viewmodel;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import co.com.interkont.wsmiobra.reporting.ReportDataNotFoundException;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaApoyoSupervisionMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaApoyosSupervisionFinancieroMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaCesionMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaCertificacionesPersonaJuridicaMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaComplementariosMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaConsolidadoAportesMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaDatosContratoCierreMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaDatosGeneralesMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaDatosPresupuestalesMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaDetalleEntregaAheMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaDocumentosAportadosMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaEjecucionFinancieraMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaGarantiasMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaGeneralidadesMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaInterventoriaMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaModificacionesMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaObligacionesEjecutadasMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaPilaPeriodoMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaRetencionMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaSeguimientoContratoMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaSupervisionMapper;
import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaTerminacionAnticipadaMapper;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaApoyoSupervisionRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaApoyosSupervisionFinancieroRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaCesionRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaCertificacionesPersonaJuridicaRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaComplementariosRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaComplementariosRow;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaConsolidadoAportesRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaDatosContratoCierreRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaDatosGeneralesRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaDatosGeneralesRow;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaDatosPresupuestalesRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaDetalleEntregaAheRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaDocumentosCuentaRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaDocumentosEjecucionRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaEjecucionFinancieraRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaGarantiasRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaInterventoriaRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaLugarEjecucionRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaLugarEjecucionRow;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaModificacionesRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaObligacionesEjecutadasRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaPilaPeriodoRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaPilaPeriodoRow;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaRetencionRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaRetencionRow;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaSeguimientoContratoRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaSeguimientoHeaderRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaSeguimientoHeaderRow;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaSupervisionRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaTerminacionAnticipadaRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaTotalCotizadoRepository;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaTotalCotizadoRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.FirmaContratista;

/**
 * Ensambla {@link ReporteContratistaViewModel} desde consultas nativas homologadas al BIRT.
 */
@Component
public class ReporteContratistaData {

    private static final FirmaContratista FIRMA_CONTRATISTA = new FirmaContratista(
            "Certifico que la información aquí suministrada corresponde a mi gestión, es veraz, "
                    + "se encuentra actualizada",
            "y cuenta con los documentos y soportes respectivos");

    @Autowired
    private ReporteContratistaDatosGeneralesRepository datosGeneralesRepository;
    @Autowired
    private ReporteContratistaSeguimientoHeaderRepository seguimientoHeaderRepository;
    @Autowired
    private ReporteContratistaPilaPeriodoRepository pilaPeriodoRepository;
    @Autowired
    private ReporteContratistaLugarEjecucionRepository lugarEjecucionRepository;
    @Autowired
    private ReporteContratistaDatosPresupuestalesRepository datosPresupuestalesRepository;
    @Autowired
    private ReporteContratistaModificacionesRepository modificacionesRepository;
    @Autowired
    private ReporteContratistaCesionRepository cesionRepository;
    @Autowired
    private ReporteContratistaTerminacionAnticipadaRepository terminacionAnticipadaRepository;
    @Autowired
    private ReporteContratistaGarantiasRepository garantiasRepository;
    @Autowired
    private ReporteContratistaDatosContratoCierreRepository datosContratoCierreRepository;
    @Autowired
    private ReporteContratistaInterventoriaRepository interventoriaRepository;
    @Autowired
    private ReporteContratistaSupervisionRepository supervisionRepository;
    @Autowired
    private ReporteContratistaApoyoSupervisionRepository apoyoSupervisionRepository;
    @Autowired
    private ReporteContratistaSeguimientoContratoRepository seguimientoContratoRepository;
    @Autowired
    private ReporteContratistaObligacionesEjecutadasRepository obligacionesEjecutadasRepository;
    @Autowired
    private ReporteContratistaDetalleEntregaAheRepository detalleEntregaAheRepository;
    @Autowired
    private ReporteContratistaTotalCotizadoRepository totalCotizadoRepository;
    @Autowired
    private ReporteContratistaConsolidadoAportesRepository consolidadoAportesRepository;
    @Autowired
    private ReporteContratistaCertificacionesPersonaJuridicaRepository certificacionesPersonaJuridicaRepository;
    @Autowired
    private ReporteContratistaEjecucionFinancieraRepository ejecucionFinancieraRepository;
    @Autowired
    private ReporteContratistaApoyosSupervisionFinancieroRepository apoyosSupervisionFinancieroRepository;
    @Autowired
    private ReporteContratistaComplementariosRepository complementariosRepository;
    @Autowired
    private ReporteContratistaRetencionRepository retencionRepository;
    @Autowired
    private ReporteContratistaDocumentosCuentaRepository documentosCuentaRepository;
    @Autowired
    private ReporteContratistaDocumentosEjecucionRepository documentosEjecucionRepository;

    public ReporteContratistaViewModel build(String businessKey) {
        int reportId = parseReportId(businessKey);

        List<ReporteContratistaDatosGeneralesRow> datosGeneralesRows =
                datosGeneralesRepository.findByReportId(reportId);
        if (datosGeneralesRows.isEmpty()) {
            throw new ReportDataNotFoundException(
                    "No se encontraron datos del reporte para reportId (businessKey) = " + reportId);
        }
        ReporteContratistaDatosGeneralesRow datosGenerales = datosGeneralesRows.get(0);

        ReporteContratistaSeguimientoHeaderRow seguimientoHeader =
                firstOrNull(seguimientoHeaderRepository.findByReportId(reportId));
        ReporteContratistaPilaPeriodoRow pilaPeriodo = firstOrNull(pilaPeriodoRepository.findByReportId(reportId));
        ReporteContratistaLugarEjecucionRow lugarEjecucion = firstOrNull(lugarEjecucionRepository.findByReportId(reportId));

        String codigoReporte = datosGenerales.getCodigoReporte() != null
                ? datosGenerales.getCodigoReporte()
                : businessKey;

        ReporteContratistaComplementariosRow complementarios =
                firstOrNull(complementariosRepository.findByReportId(reportId));
        ReporteContratistaRetencionRow retencion = firstOrNull(retencionRepository.findByReportId(reportId));
        ReporteContratistaTotalCotizadoRow totalCotizado = firstOrNull(totalCotizadoRepository.findByReportId(reportId));

        String totalCotizarContrato = totalCotizado != null && totalCotizado.getTotalACotizar() != null
                ? totalCotizado.getTotalACotizar().toPlainString()
                : null;
        String diferenciaContrato = totalCotizado != null && totalCotizado.getDiferencia() != null
                ? totalCotizado.getDiferencia().toPlainString()
                : null;

        var detalleEntregaRows = detalleEntregaAheRepository.findByReportId(reportId);

        return new ReporteContratistaViewModel.Builder(businessKey)
                .alimentarGeneralidadesDelContrato(
                        ReporteContratistaGeneralidadesMapper.toGeneralidadesDelContrato(
                                codigoReporte, datosGenerales, seguimientoHeader, pilaPeriodo, lugarEjecucion))
                .alimentarDatosDelContrato(ReporteContratistaDatosGeneralesMapper.toDatosDelContrato(datosGenerales))
                .alimentarDatosPresupuestales(
                        ReporteContratistaDatosPresupuestalesMapper.toDatosPresupuestales(
                                datosPresupuestalesRepository.findByReportId(reportId)))
                .alimentarModificaciones(
                        ReporteContratistaModificacionesMapper.toModificaciones(
                                modificacionesRepository.findByReportId(reportId, reportId)))
                .alimentarCesion(ReporteContratistaCesionMapper.toCesion(cesionRepository.findByReportId(reportId)))
                .alimentarTerminacionAnticipada(
                        ReporteContratistaTerminacionAnticipadaMapper.toTerminacionAnticipada(
                                firstOrNull(terminacionAnticipadaRepository.findByReportId(reportId))))
                .alimentarGarantias(
                        ReporteContratistaGarantiasMapper.toGarantias(garantiasRepository.findByReportId(reportId)))
                .alimentarDatosContratoCierre(
                        ReporteContratistaDatosContratoCierreMapper.toDatosContratoCierre(
                                firstOrNull(datosContratoCierreRepository.findByReportId(reportId))))
                .alimentarInterventoriaControlSeguimiento(
                        ReporteContratistaInterventoriaMapper.toInterventoria(
                                firstOrNull(interventoriaRepository.findByReportId(reportId))))
                .alimentarSupervision(
                        ReporteContratistaSupervisionMapper.toSupervision(
                                supervisionRepository.findByReportId(reportId, reportId)))
                .alimentarApoyoSupervision(
                        ReporteContratistaApoyoSupervisionMapper.toApoyoSupervision(
                                apoyoSupervisionRepository.findByReportId(reportId, reportId)))
                .alimentarSeguimientoContrato(
                        ReporteContratistaSeguimientoContratoMapper.toSeguimientoContrato(
                                firstOrNull(seguimientoContratoRepository.findByReportId(reportId))))
                .alimentarObligacionesEjecutadas(
                        ReporteContratistaObligacionesEjecutadasMapper.toObligacionesEjecutadas(
                                obligacionesEjecutadasRepository.findByReportId(reportId)))
                .alimentarDetalleEntregaAhe(
                        ReporteContratistaDetalleEntregaAheMapper.toDetalleEntregaAhe(detalleEntregaRows))
                .alimentarAnalisisEjecucion(
                        ReporteContratistaDetalleEntregaAheMapper.toAnalisisEjecucion(detalleEntregaRows))
                .alimentarObligacionesSeguridadSocial(
                        ReporteContratistaPilaPeriodoMapper.toObligacionesSeguridadSocial(
                                pilaPeriodo, totalCotizarContrato, diferenciaContrato))
                .alimentarConsolidadoAportes(
                        ReporteContratistaConsolidadoAportesMapper.toConsolidadoAportes(
                                consolidadoAportesRepository.findByReportId(reportId)))
                .alimentarCertificacionesPersonaJuridica(
                        ReporteContratistaCertificacionesPersonaJuridicaMapper.toCertificaciones(
                                certificacionesPersonaJuridicaRepository.findByReportId(reportId)))
                .alimentarEjecucionFinanciera(
                        ReporteContratistaEjecucionFinancieraMapper.toEjecucionFinanciera(
                                ejecucionFinancieraRepository.findByReportId(reportId)))
                .alimentarApoyosSupervisionFinanciero(
                        ReporteContratistaApoyosSupervisionFinancieroMapper.toApoyosSupervisionFinanciero(
                                apoyosSupervisionFinancieroRepository.findByReportId(reportId)))
                .alimentarTemasACargo(ReporteContratistaComplementariosMapper.toTemasACargo(complementarios))
                .alimentarTemasACargoNarrativa(ReporteContratistaComplementariosMapper.toTemasACargoNarrativa(complementarios))
                .alimentarDeclaracionJuramentada(ReporteContratistaRetencionMapper.toDeclaracionJuramentada(retencion))
                .alimentarDeducciones(ReporteContratistaRetencionMapper.toDeducciones(retencion))
                .alimentarInformacionDependientes(
                        ReporteContratistaRetencionMapper.toInformacionDependientes(retencion))
                .alimentarObservaciones(ReporteContratistaRetencionMapper.toObservaciones(retencion))
                .alimentarFondoEmpleados(ReporteContratistaComplementariosMapper.toFondoEmpleados(complementarios))
                .alimentarEmbargosContratista(
                        ReporteContratistaComplementariosMapper.toEmbargosContratista(complementarios))
                .alimentarEmbargosDetalle(ReporteContratistaComplementariosMapper.toEmbargosDetalle(complementarios))
                .alimentarObservacionesPeriodoCertificado(
                        ReporteContratistaComplementariosMapper.toObservacionesPeriodoCertificado(complementarios))
                .alimentarDocumentosAportados(
                        ReporteContratistaDocumentosAportadosMapper.toDocumentosAportados(
                                documentosCuentaRepository.findByReportId(reportId),
                                documentosEjecucionRepository.findByReportId(reportId)))
                .alimentarFirmaContratista(FIRMA_CONTRATISTA)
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
