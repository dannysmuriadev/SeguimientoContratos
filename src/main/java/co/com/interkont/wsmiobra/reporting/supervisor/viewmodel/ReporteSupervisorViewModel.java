package co.com.interkont.wsmiobra.reporting.supervisor.viewmodel;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Modelo de vista del reporte supervisor: un DTO por cada sección {@code .hdr} de la plantilla.
 */
@Getter
@AllArgsConstructor
public class ReporteSupervisorViewModel {

    private final CertificacionSupervision certificacionSupervision;
    private final LugarEjecucionInversion lugarEjecucionInversion;
    private final Modificaciones modificaciones;
    private final FormasPagoModificacion formasPagoModificacion;
    private final CodigoBpinObligar codigoBpinObligar;
    private final CodigoRubroObligar codigoRubroObligar;
    private final ObservacionesPago observacionesPago;
    private final ValidacionesApoyoSupervision validacionesApoyoSupervision;
    private final CertificacionSupervisor certificacionSupervisor;

    @Getter
    @AllArgsConstructor
    public static class CertificacionSupervision {
        private final String fechaCertificacion;
        private final String unidadEjecutoraGasto;
        private final String numeroContrato;
        private final String numeroRatificacion;
        private final String tipoContratista;
        private final String tipoContrato;
        private final String nombreContratista;
        private final String identificacionContratista;
        private final String nombreRepresentanteLegal;
        private final String identificacionRepresentanteLegal;
        private final String fechaTerminacionContrato;
        private final String valorFinalContrato;
        private final String tipoPago;
        private final String periodoInformado;
        private final String numeroInforme;
        private final String numeroFactura;
        private final String fechaFactura;
        private final String valorIva;
        private final String valorAPagar;
        private final String valorAPagarLetras;
        private final String numeroCuentaBancaria;
        private final String tipoCuenta;
        private final String entidadFinanciera;
        private final String valorHonorariosSinIva;
        private final String valorCotizado;
        private final String periodoCotizado;
        private final String nivelRiesgo;
    }

    @Getter
    @AllArgsConstructor
    public static class LugarEjecucionInversion {
        private final List<FilaLugar> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaLugar {
        private final String lugarEjecucion;
        private final String porcentajeInversion;
    }

    @Getter
    @AllArgsConstructor
    public static class Modificaciones {
        private final List<FilaModificacion> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaModificacion {
        private final String tipoModificacion;
        private final String fechaSuscripcion;
        private final String extremosModificacion;
        private final String valorModificacion;
        private final String fechaReinicio;
    }

    @Getter
    @AllArgsConstructor
    public static class FormasPagoModificacion {
        private final List<FilaFormaPago> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaFormaPago {
        private final String formaPago;
        private final String fechaModificacion;
        private final String descripcion;
    }

    @Getter
    @AllArgsConstructor
    public static class CodigoBpinObligar {
        private final List<FilaBpinObligar> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaBpinObligar {
        private final String rubro;
        private final String descripcion;
        private final String valorAObligar;
    }

    @Getter
    @AllArgsConstructor
    public static class CodigoRubroObligar {
        private final List<FilaRubroObligar> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaRubroObligar {
        private final String idPosicionUso;
        private final String descripcionPosicionUso;
        private final String idUsoPresupuestal;
        private final String descripcionUsoPresupuestal;
        private final String valorAObligar;
    }

    @Getter
    @AllArgsConstructor
    public static class ObservacionesPago {
        private final String texto;
    }

    @Getter
    @AllArgsConstructor
    public static class ValidacionesApoyoSupervision {
        private final List<FilaApoyo> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaApoyo {
        private final String descripcionApoyo;
    }

    @Getter
    @AllArgsConstructor
    public static class CertificacionSupervisor {
        private final String consecutivoReporte;
        private final List<FilaItemCertificacion> items;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaItemCertificacion {
        private final String descripcionItem;
    }

    public static final class Builder {

        private CertificacionSupervision certificacionSupervision;
        private LugarEjecucionInversion lugarEjecucionInversion;
        private Modificaciones modificaciones;
        private FormasPagoModificacion formasPagoModificacion;
        private CodigoBpinObligar codigoBpinObligar;
        private CodigoRubroObligar codigoRubroObligar;
        private ObservacionesPago observacionesPago;
        private ValidacionesApoyoSupervision validacionesApoyoSupervision;
        private CertificacionSupervisor certificacionSupervisor;

        public Builder alimentarCertificacionSupervision(CertificacionSupervision seccion) {
            this.certificacionSupervision = seccion;
            return this;
        }

        public Builder alimentarLugarEjecucionInversion(LugarEjecucionInversion seccion) {
            this.lugarEjecucionInversion = seccion;
            return this;
        }

        public Builder alimentarModificaciones(Modificaciones seccion) {
            this.modificaciones = seccion;
            return this;
        }

        public Builder alimentarFormasPagoModificacion(FormasPagoModificacion seccion) {
            this.formasPagoModificacion = seccion;
            return this;
        }

        public Builder alimentarCodigoBpinObligar(CodigoBpinObligar seccion) {
            this.codigoBpinObligar = seccion;
            return this;
        }

        public Builder alimentarCodigoRubroObligar(CodigoRubroObligar seccion) {
            this.codigoRubroObligar = seccion;
            return this;
        }

        public Builder alimentarObservacionesPago(ObservacionesPago seccion) {
            this.observacionesPago = seccion;
            return this;
        }

        public Builder alimentarValidacionesApoyoSupervision(ValidacionesApoyoSupervision seccion) {
            this.validacionesApoyoSupervision = seccion;
            return this;
        }

        public Builder alimentarCertificacionSupervisor(CertificacionSupervisor seccion) {
            this.certificacionSupervisor = seccion;
            return this;
        }

        public ReporteSupervisorViewModel build() {
            return new ReporteSupervisorViewModel(
                    certificacionSupervision,
                    lugarEjecucionInversion,
                    modificaciones,
                    formasPagoModificacion,
                    codigoBpinObligar,
                    codigoRubroObligar,
                    observacionesPago,
                    validacionesApoyoSupervision,
                    certificacionSupervisor);
        }
    }
}
