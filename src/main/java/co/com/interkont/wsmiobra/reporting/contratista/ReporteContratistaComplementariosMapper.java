package co.com.interkont.wsmiobra.reporting.contratista;

import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaComplementariosRow;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.EmbargosContratista;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.EmbargosDetalle;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.FondoEmpleados;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.ObservacionesPeriodoCertificado;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.TemasACargo;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel.TemasACargoNarrativa;
import co.com.interkont.wsmiobra.reporting.ReportingFormatUtils;

/** Mapea datos complementarios del contratista. */
public final class ReporteContratistaComplementariosMapper {

    private static final String TEXTO_BANCO_DAVIVIENDA =
            "POR FAVOR CONSIGNAR ESTE VALOR AL BANCO DAVIVIENDA EN LA CUENTA CORRIENTE "
                    + "489469999622 A NOMBRE DEL FONDO DE EMPLEADOS UNGRD SNGRD NIT 900.817.648-4";

    private ReporteContratistaComplementariosMapper() {
    }

    public static TemasACargo toTemasACargo(ReporteContratistaComplementariosRow row) {
        return new TemasACargo(row != null
                ? ReportingFormatUtils.txt(row.getTemasCargo())
                : ReportingFormatUtils.txt(null));
    }

    public static TemasACargoNarrativa toTemasACargoNarrativa(ReporteContratistaComplementariosRow row) {
        return new TemasACargoNarrativa(row != null
                ? ReportingFormatUtils.txt(row.getTemasCargo())
                : ReportingFormatUtils.txt(null));
    }

    public static FondoEmpleados toFondoEmpleados(ReporteContratistaComplementariosRow row) {
        if (row == null) {
            return new FondoEmpleados(false, false, ReportingFormatUtils.txt(null), TEXTO_BANCO_DAVIVIENDA);
        }
        return new FondoEmpleados(
                si(row.getAfiliadoPension()),
                si(row.getAutorizaDescuento()),
                ReportingFormatUtils.formatMoneda(row.getValorDescuento()),
                TEXTO_BANCO_DAVIVIENDA);
    }

    public static EmbargosContratista toEmbargosContratista(ReporteContratistaComplementariosRow row) {
        if (row == null) {
            return new EmbargosContratista(false, ReportingFormatUtils.txt(null));
        }
        return new EmbargosContratista(
                si(row.getTieneEmbargosVigentes()),
                ReportingFormatUtils.txt(row.getDetalleEmbargo()));
    }

    public static EmbargosDetalle toEmbargosDetalle(ReporteContratistaComplementariosRow row) {
        if (row == null) {
            return new EmbargosDetalle(ReportingFormatUtils.txt(null), ReportingFormatUtils.txt(null));
        }
        return new EmbargosDetalle(
                ReportingFormatUtils.txt(row.getTieneEmbargosVigentes()),
                ReportingFormatUtils.txt(row.getDetalleEmbargo()));
    }

    public static ObservacionesPeriodoCertificado toObservacionesPeriodoCertificado(
            ReporteContratistaComplementariosRow row) {
        return new ObservacionesPeriodoCertificado(row != null
                ? ReportingFormatUtils.txt(row.getObservacionesPeriodoCertificado())
                : ReportingFormatUtils.txt(null));
    }

    private static boolean si(String value) {
        return value != null && value.trim().equalsIgnoreCase("SI");
    }
}
