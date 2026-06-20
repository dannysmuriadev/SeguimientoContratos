package co.com.interkont.wsmiobra.reporting.contratista;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaDatosGeneralesRow;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaGeneralidadesRow;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaLugarEjecucionRow;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaPilaPeriodoRow;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaSeguimientoHeaderRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/**
 * Mapea filas nativas de generalidades al
 * {@link ReporteContratistaViewModel.GeneralidadesDelContrato} del PDF.
 */
public final class ReporteContratistaGeneralidadesMapper {

    private ReporteContratistaGeneralidadesMapper() {
    }

    public static ReporteContratistaViewModel.GeneralidadesDelContrato toGeneralidadesDelContrato(
            ReporteContratistaGeneralidadesRow row) {
        return new ReporteContratistaViewModel.GeneralidadesDelContrato(
                ReportingFormatUtils.formatFecha(row.getFechaInicio()),
                ReportingFormatUtils.txt(row.getCodigoReporte()),
                ReportingFormatUtils.txt(row.getNumeroContrato()),
                ReportingFormatUtils.txt(row.getNumeroRatificacion()),
                ReportingFormatUtils.tipoContratistaEtiqueta(row.getTipoPersonaJuridica()),
                ReportingFormatUtils.txt(row.getTipoContrato()),
                ReportingFormatUtils.txt(row.getNombreContratista()),
                ReportingFormatUtils.txt(row.getDocumentoContratista()),
                ReportingFormatUtils.txt(row.getNombreRepresentanteLegal()),
                ReportingFormatUtils.txt(row.getDocumentoRepresentanteLegal()),
                ReportingFormatUtils.txt(row.getObjetoContrato()),
                ReportingFormatUtils.txt(row.getDependencia() != null ? row.getDependencia() : "UNGRD"),
                ReportingFormatUtils.txt(row.getContratante() != null ? row.getContratante() : "UNGRD"),
                ReportingFormatUtils.txt(row.getLugarEjecucion()),
                ReportingFormatUtils.txt(row.getCorreoContratista()),
                ReportingFormatUtils.txt(row.getValorHonorariosSinIva()),
                ReportingFormatUtils.txt(row.getValorIva()),
                ReportingFormatUtils.txt(row.getDerivadoOrdenCompra()),
                ReportingFormatUtils.txt(row.getDerivadoOrdenProveeduria()));
    }

    public static ReporteContratistaViewModel.GeneralidadesDelContrato toGeneralidadesDelContrato(
            String codigoReporte,
            ReporteContratistaDatosGeneralesRow datosGenerales,
            ReporteContratistaSeguimientoHeaderRow seguimientoHeader,
            ReporteContratistaPilaPeriodoRow pilaPeriodo,
            ReporteContratistaLugarEjecucionRow lugarEjecucion) {
        return new ReporteContratistaViewModel.GeneralidadesDelContrato(
                ReporteContratistaDatosGeneralesMapper.fechaReporte(datosGenerales),
                ReportingFormatUtils.txt(codigoReporte),
                ReporteContratistaDatosGeneralesMapper.numeroContrato(datosGenerales),
                ReporteContratistaSeguimientoHeaderMapper.numeroRatificacion(seguimientoHeader),
                ReporteContratistaDatosGeneralesMapper.tipoContratista(datosGenerales),
                ReporteContratistaDatosGeneralesMapper.tipoContrato(datosGenerales),
                ReporteContratistaDatosGeneralesMapper.nombreContratista(datosGenerales),
                ReporteContratistaDatosGeneralesMapper.documentoContratista(datosGenerales),
                ReporteContratistaDatosGeneralesMapper.nombreRepresentanteLegal(datosGenerales),
                ReporteContratistaDatosGeneralesMapper.documentoRepresentanteLegal(datosGenerales),
                ReporteContratistaDatosGeneralesMapper.objetoContrato(datosGenerales),
                ReporteContratistaDatosGeneralesMapper.dependencia(datosGenerales),
                ReporteContratistaDatosGeneralesMapper.contratante(datosGenerales),
                ReporteContratistaLugarEjecucionMapper.lugarEjecucion(lugarEjecucion),
                ReporteContratistaDatosGeneralesMapper.correoContratista(datosGenerales),
                ReporteContratistaPilaPeriodoMapper.valorHonorariosSinIva(pilaPeriodo),
                ReporteContratistaSeguimientoHeaderMapper.valorIva(seguimientoHeader),
                ReportingFormatUtils.txt("NO"),
                ReportingFormatUtils.txt("NO"));
    }
}
