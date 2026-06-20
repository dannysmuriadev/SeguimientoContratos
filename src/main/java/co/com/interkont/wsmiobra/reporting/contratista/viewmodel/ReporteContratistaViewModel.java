package co.com.interkont.wsmiobra.reporting.contratista.viewmodel;

import java.util.List;

import co.com.interkont.wsmiobra.reporting.contratista.ReporteContratistaGeneralidadesMapper;
import co.com.interkont.wsmiobra.repository.reporting.contratista.ReporteContratistaGeneralidadesRow;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Modelo de vista del Reporte Contratista: un DTO por cada sección {@code .hdr} de la plantilla.
 */
@Getter
@AllArgsConstructor
public class ReporteContratistaViewModel {

    private final String businessKey;
    private final GeneralidadesDelContrato generalidadesDelContrato;
    private final DatosDelContrato datosDelContrato;
    private final DatosPresupuestales datosPresupuestales;
    private final Modificaciones modificaciones;
    private final Cesion cesion;
    private final TerminacionAnticipada terminacionAnticipada;
    private final Garantias garantias;
    private final DatosContratoCierre datosContratoCierre;
    private final InterventoriaControlSeguimiento interventoriaControlSeguimiento;
    private final Supervision supervision;
    private final ApoyoSupervision apoyoSupervision;
    private final SeguimientoContrato seguimientoContrato;
    private final ObligacionesEjecutadas obligacionesEjecutadas;
    private final DetalleEntregaAhe detalleEntregaAhe;
    private final AnalisisEjecucion analisisEjecucion;
    private final ObligacionesSeguridadSocial obligacionesSeguridadSocial;
    private final ConsolidadoAportes consolidadoAportes;
    private final CertificacionesPersonaJuridica certificacionesPersonaJuridica;
    private final EjecucionFinanciera ejecucionFinanciera;
    private final ApoyosSupervisionFinanciero apoyosSupervisionFinanciero;
    private final TemasACargo temasACargo;
    private final TemasACargoNarrativa temasACargoNarrativa;
    private final DeclaracionJuramentada declaracionJuramentada;
    private final Deducciones deducciones;
    private final InformacionDependientes informacionDependientes;
    private final Observaciones observaciones;
    private final FondoEmpleados fondoEmpleados;
    private final EmbargosContratista embargosContratista;
    private final EmbargosDetalle embargosDetalle;
    private final ObservacionesPeriodoCertificado observacionesPeriodoCertificado;
    private final DocumentosAportados documentosAportados;
    private final FirmaContratista firmaContratista;

    @Getter
    @AllArgsConstructor
    public static class GeneralidadesDelContrato {
        private final String fechaReporte;
        private final String codigoReporte;
        private final String numeroContrato;
        private final String numeroRatificacion;
        private final String tipoContratista;
        private final String tipoContrato;
        private final String nombreContratista;
        private final String nitContratista;
        private final String nombreRepresentanteLegal;
        private final String nitRepresentanteLegal;
        private final String objetoContrato;
        private final String dependencia;
        private final String contratante;
        private final String lugarEjecucion;
        private final String correoContratista;
        private final String valorHonorariosSinIva;
        private final String valorIva;
        private final String derivadoOrdenCompra;
        private final String derivadoOrdenProveeduria;
    }

    @Getter
    @AllArgsConstructor
    public static class DatosDelContrato {
        private final String fechaSuscripcion;
        private final String fechaInicio;
        private final String fechaTerminacion;
        private final String valorContrato;
        private final String valorAnticipo;
        private final String formaPago;
    }

    @Getter
    @AllArgsConstructor
    public static class DatosPresupuestales {
        private final List<FilaDatosPresupuestales> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaDatosPresupuestales {
        private final String amparoPresupuestal;
        private final String fuenteCdp;
        private final String numeroCdp;
        private final String valorCdp;
        private final String fechaCdp;
        private final String numeroRegistroCompromiso;
        private final String valorRegistroCompromiso;
        private final String fechaRegistroCompromiso;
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
        private final String fechaSuscripcionModificacion;
        private final String extremosModificacion;
        private final String valorModificacion;
        private final String fechaReinicio;
    }

    @Getter
    @AllArgsConstructor
    public static class Cesion {
        private final List<FilaCesion> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaCesion {
        private final String tipoCesion;
        private final String nombreCedente;
        private final String idCedente;
        private final String nombreCesionario;
        private final String idCesionario;
    }

    @Getter
    @AllArgsConstructor
    public static class TerminacionAnticipada {
        private final String nota;
    }

    @Getter
    @AllArgsConstructor
    public static class Garantias {
        private final List<FilaGarantia> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaGarantia {
        private final String instrumentoAmparado;
        private final String tipoAmparo;
        private final String numeroAmparo;
        private final String asegurador;
        private final String fechaExpedicion;
        private final String vigenciaDesde;
        private final String vigenciaHasta;
        private final String valorAmparo;
        private final String fechaAprobacion;
    }

    @Getter
    @AllArgsConstructor
    public static class DatosContratoCierre {
        private final String fechaTerminacionFinal;
        private final String valorFinalContrato;
    }

    @Getter
    @AllArgsConstructor
    public static class InterventoriaControlSeguimiento {
        private final String numeroContrato;
        private final String fechaSuscripcion;
        private final String nombreContratista;
        private final String numeroIdentificacion;
    }

    @Getter
    @AllArgsConstructor
    public static class Supervision {
        private final List<FilaSupervision> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaSupervision {
        private final String supervisorOrdenador;
        private final String cargo;
        private final String nombresApellidos;
        private final String desde;
        private final String hasta;
    }

    @Getter
    @AllArgsConstructor
    public static class ApoyoSupervision {
        private final List<FilaApoyoSupervision> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaApoyoSupervision {
        private final String apoyoSupervision;
        private final String nombresApellidos;
        private final String desde;
        private final String hasta;
    }

    @Getter
    @AllArgsConstructor
    public static class SeguimientoContrato {
        private final String tipoPago;
        private final String periodoInformadoDesde;
        private final String periodoInformadoHasta;
        private final String numeroInforme;
        private final String numeroFactura;
        private final String fechaFactura;
        private final String valorIvaFactura;
        private final String valorAPagar;
        private final String valorAPagarLetras;
    }

    @Getter
    @AllArgsConstructor
    public static class ObligacionesEjecutadas {
        private final List<FilaObligacionEjecutada> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaObligacionEjecutada {
        private final String numero;
        private final String obligacionesEspecificas;
        private final String actividadesRealizadas;
        private final String productoGenerado;
    }

    @Getter
    @AllArgsConstructor
    public static class DetalleEntregaAhe {
        private final List<FilaEntregaAhe> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaEntregaAhe {
        private final String municipio;
        private final String kitAlimentario;
        private final String kitAseo;
        private final String kitCocina;
        private final String hamacas;
        private final String sabanas;
        private final String toldillos;
    }

    @Getter
    @AllArgsConstructor
    public static class AnalisisEjecucion {
        private final String texto;
    }

    @Getter
    @AllArgsConstructor
    public static class ObligacionesSeguridadSocial {
        private final String nivelRiesgoArl;
        private final String cotizaPension;
        private final String valorHonorariosSinIva;
        private final String valorCotizarPeriodo;
        private final String diferenciaPeriodo;
        private final String valorTotalCotizarContrato;
        private final String valorTotalCotizado;
        private final String diferencia;
    }

    @Getter
    @AllArgsConstructor
    public static class ConsolidadoAportes {
        private final String texto;
    }

    @Getter
    @AllArgsConstructor
    public static class CertificacionesPersonaJuridica {
        private final List<FilaCertificacionJuridica> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaCertificacionJuridica {
        private final String periodoCertificado;
        private final String fechaCertificacion;
        private final String datosQuienExpide;
        private final String numeroIdentificacion;
        private final String tarjetaProfesional;
    }

    @Getter
    @AllArgsConstructor
    public static class EjecucionFinanciera {
        private final List<FilaEjecucionFinanciera> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaEjecucionFinanciera {
        private final String fechaCorte;
        private final String numeroFactura;
        private final String valorCobrado;
        private final String valorEjecutado;
        private final String saldoContrato;
        private final String porcentajeEjecutado;
        private final String porcentajePendiente;
        private final String diasEjecutados;
        private final String porcentajePlazo;
        private final String porcentajeEjecucionFisica;
    }

    @Getter
    @AllArgsConstructor
    public static class ApoyosSupervisionFinanciero {
        private final List<FilaApoyoSupervisionFinanciero> filas;
    }

    @Getter
    @AllArgsConstructor
    public static class FilaApoyoSupervisionFinanciero {
        private final String numeroContratoConvenio;
        private final String nombreContratistaPartes;
        private final String valor;
        private final String estado;
        private final String porcentajeFisico;
        private final String porcentajeFinanciero;
        private final String observaciones;
    }

    @Getter
    @AllArgsConstructor
    public static class TemasACargo {
        private final String texto;
    }

    @Getter
    @AllArgsConstructor
    public static class TemasACargoNarrativa {
        private final String texto;
    }

    @Getter
    @AllArgsConstructor
    public static class DeclaracionJuramentada {
        private final String textoLeyes;
        private final boolean ingresosSuperiores1400Uvt;
    }

    @Getter
    @AllArgsConstructor
    public static class Deducciones {
        private final boolean deduccionAfc;
        private final boolean deduccionPensionVoluntaria;
        private final boolean deduccionVivienda;
        private final boolean deduccionPrepagada;
    }

    @Getter
    @AllArgsConstructor
    public static class InformacionDependientes {
        private final boolean depHijosMenor18;
        private final boolean depHijos18a23;
        private final boolean depHijosMayor18Dependencia;
        private final boolean depConyuge;
        private final boolean depPadresHermanos;
    }

    @Getter
    @AllArgsConstructor
    public static class Observaciones {
        private final String texto;
    }

    @Getter
    @AllArgsConstructor
    public static class FondoEmpleados {
        private final boolean afiliado;
        private final boolean autorizaDescuento;
        private final String valorDescuento;
        private final String textoBancoDavivienda;
    }

    @Getter
    @AllArgsConstructor
    public static class EmbargosContratista {
        private final boolean embargosVigentes;
        private final String embargosAFavorDe;
    }

    @Getter
    @AllArgsConstructor
    public static class EmbargosDetalle {
        private final String embargosSiNo;
        private final String embargosFavorDeDetalle;
    }

    @Getter
    @AllArgsConstructor
    public static class ObservacionesPeriodoCertificado {
        private final String texto;
    }

    @Getter
    @AllArgsConstructor
    public static class DocumentosAportados {
        private final String soportesCuenta;
        private final String ejecucion;
    }

    @Getter
    @AllArgsConstructor
    public static class FirmaContratista {
        private final String certificacionLinea1;
        private final String certificacionLinea2;
    }

    public static final class Builder {

        private final String businessKey;
        private GeneralidadesDelContrato generalidadesDelContrato;
        private DatosDelContrato datosDelContrato;
        private DatosPresupuestales datosPresupuestales;
        private Modificaciones modificaciones;
        private Cesion cesion;
        private TerminacionAnticipada terminacionAnticipada;
        private Garantias garantias;
        private DatosContratoCierre datosContratoCierre;
        private InterventoriaControlSeguimiento interventoriaControlSeguimiento;
        private Supervision supervision;
        private ApoyoSupervision apoyoSupervision;
        private SeguimientoContrato seguimientoContrato;
        private ObligacionesEjecutadas obligacionesEjecutadas;
        private DetalleEntregaAhe detalleEntregaAhe;
        private AnalisisEjecucion analisisEjecucion;
        private ObligacionesSeguridadSocial obligacionesSeguridadSocial;
        private ConsolidadoAportes consolidadoAportes;
        private CertificacionesPersonaJuridica certificacionesPersonaJuridica;
        private EjecucionFinanciera ejecucionFinanciera;
        private ApoyosSupervisionFinanciero apoyosSupervisionFinanciero;
        private TemasACargo temasACargo;
        private TemasACargoNarrativa temasACargoNarrativa;
        private DeclaracionJuramentada declaracionJuramentada;
        private Deducciones deducciones;
        private InformacionDependientes informacionDependientes;
        private Observaciones observaciones;
        private FondoEmpleados fondoEmpleados;
        private EmbargosContratista embargosContratista;
        private EmbargosDetalle embargosDetalle;
        private ObservacionesPeriodoCertificado observacionesPeriodoCertificado;
        private DocumentosAportados documentosAportados;
        private FirmaContratista firmaContratista;

        public Builder(String businessKey) {
            this.businessKey = businessKey;
        }

        public Builder alimentarGeneralidadesDelContrato(ReporteContratistaGeneralidadesRow row) {
            this.generalidadesDelContrato = ReporteContratistaGeneralidadesMapper.toGeneralidadesDelContrato(row);
            return this;
        }

        public Builder alimentarGeneralidadesDelContrato(GeneralidadesDelContrato seccion) {
            this.generalidadesDelContrato = seccion;
            return this;
        }

        public Builder alimentarDatosDelContrato(DatosDelContrato seccion) {
            this.datosDelContrato = seccion;
            return this;
        }

        public Builder alimentarDatosPresupuestales(DatosPresupuestales seccion) {
            this.datosPresupuestales = seccion;
            return this;
        }

        public Builder alimentarDatosPresupuestales(List<FilaDatosPresupuestales> filas) {
            this.datosPresupuestales = new DatosPresupuestales(filas);
            return this;
        }

        public Builder alimentarModificaciones(Modificaciones seccion) {
            this.modificaciones = seccion;
            return this;
        }

        public Builder alimentarModificaciones(List<FilaModificacion> filas) {
            this.modificaciones = new Modificaciones(filas);
            return this;
        }

        public Builder alimentarCesion(Cesion seccion) {
            this.cesion = seccion;
            return this;
        }

        public Builder alimentarCesion(List<FilaCesion> filas) {
            this.cesion = new Cesion(filas);
            return this;
        }

        public Builder alimentarTerminacionAnticipada(TerminacionAnticipada seccion) {
            this.terminacionAnticipada = seccion;
            return this;
        }

        public Builder alimentarGarantias(Garantias seccion) {
            this.garantias = seccion;
            return this;
        }

        public Builder alimentarDatosContratoCierre(DatosContratoCierre seccion) {
            this.datosContratoCierre = seccion;
            return this;
        }

        public Builder alimentarInterventoriaControlSeguimiento(InterventoriaControlSeguimiento seccion) {
            this.interventoriaControlSeguimiento = seccion;
            return this;
        }

        public Builder alimentarSupervision(Supervision seccion) {
            this.supervision = seccion;
            return this;
        }

        public Builder alimentarApoyoSupervision(ApoyoSupervision seccion) {
            this.apoyoSupervision = seccion;
            return this;
        }

        public Builder alimentarSeguimientoContrato(SeguimientoContrato seccion) {
            this.seguimientoContrato = seccion;
            return this;
        }

        public Builder alimentarObligacionesEjecutadas(ObligacionesEjecutadas seccion) {
            this.obligacionesEjecutadas = seccion;
            return this;
        }

        public Builder alimentarDetalleEntregaAhe(DetalleEntregaAhe seccion) {
            this.detalleEntregaAhe = seccion;
            return this;
        }

        public Builder alimentarAnalisisEjecucion(AnalisisEjecucion seccion) {
            this.analisisEjecucion = seccion;
            return this;
        }

        public Builder alimentarObligacionesSeguridadSocial(ObligacionesSeguridadSocial seccion) {
            this.obligacionesSeguridadSocial = seccion;
            return this;
        }

        public Builder alimentarConsolidadoAportes(ConsolidadoAportes seccion) {
            this.consolidadoAportes = seccion;
            return this;
        }

        public Builder alimentarCertificacionesPersonaJuridica(CertificacionesPersonaJuridica seccion) {
            this.certificacionesPersonaJuridica = seccion;
            return this;
        }

        public Builder alimentarEjecucionFinanciera(EjecucionFinanciera seccion) {
            this.ejecucionFinanciera = seccion;
            return this;
        }

        public Builder alimentarEjecucionFinanciera(List<FilaEjecucionFinanciera> filas) {
            this.ejecucionFinanciera = new EjecucionFinanciera(filas);
            return this;
        }

        public Builder alimentarApoyosSupervisionFinanciero(ApoyosSupervisionFinanciero seccion) {
            this.apoyosSupervisionFinanciero = seccion;
            return this;
        }

        public Builder alimentarTemasACargo(TemasACargo seccion) {
            this.temasACargo = seccion;
            return this;
        }

        public Builder alimentarTemasACargoNarrativa(TemasACargoNarrativa seccion) {
            this.temasACargoNarrativa = seccion;
            return this;
        }

        public Builder alimentarDeclaracionJuramentada(DeclaracionJuramentada seccion) {
            this.declaracionJuramentada = seccion;
            return this;
        }

        public Builder alimentarDeducciones(Deducciones seccion) {
            this.deducciones = seccion;
            return this;
        }

        public Builder alimentarInformacionDependientes(InformacionDependientes seccion) {
            this.informacionDependientes = seccion;
            return this;
        }

        public Builder alimentarObservaciones(Observaciones seccion) {
            this.observaciones = seccion;
            return this;
        }

        public Builder alimentarFondoEmpleados(FondoEmpleados seccion) {
            this.fondoEmpleados = seccion;
            return this;
        }

        public Builder alimentarEmbargosContratista(EmbargosContratista seccion) {
            this.embargosContratista = seccion;
            return this;
        }

        public Builder alimentarEmbargosDetalle(EmbargosDetalle seccion) {
            this.embargosDetalle = seccion;
            return this;
        }

        public Builder alimentarObservacionesPeriodoCertificado(ObservacionesPeriodoCertificado seccion) {
            this.observacionesPeriodoCertificado = seccion;
            return this;
        }

        public Builder alimentarDocumentosAportados(DocumentosAportados seccion) {
            this.documentosAportados = seccion;
            return this;
        }

        public Builder alimentarFirmaContratista(FirmaContratista seccion) {
            this.firmaContratista = seccion;
            return this;
        }

        public ReporteContratistaViewModel build() {
            return new ReporteContratistaViewModel(
                    businessKey,
                    generalidadesDelContrato,
                    datosDelContrato,
                    datosPresupuestales,
                    modificaciones,
                    cesion,
                    terminacionAnticipada,
                    garantias,
                    datosContratoCierre,
                    interventoriaControlSeguimiento,
                    supervision,
                    apoyoSupervision,
                    seguimientoContrato,
                    obligacionesEjecutadas,
                    detalleEntregaAhe,
                    analisisEjecucion,
                    obligacionesSeguridadSocial,
                    consolidadoAportes,
                    certificacionesPersonaJuridica,
                    ejecucionFinanciera,
                    apoyosSupervisionFinanciero,
                    temasACargo,
                    temasACargoNarrativa,
                    declaracionJuramentada,
                    deducciones,
                    informacionDependientes,
                    observaciones,
                    fondoEmpleados,
                    embargosContratista,
                    embargosDetalle,
                    observacionesPeriodoCertificado,
                    documentosAportados,
                    firmaContratista);
        }
    }
}
