package co.com.interkont.wsmiobra.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "payment_tracking_step_pila", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingStepPila {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_step_pila_id_seq",
        sequenceName = "seguimientos.payment_tracking_step_pila_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_step_pila_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "report_id")
    private Integer reportId;

    @Column(name = "valor_honorarios")
    private BigDecimal valorHonorarios;

    @Column(name = "ibc_calculado")
    private BigDecimal ibcCalculado;

    @Column(name = "nivel_riesgo_arl")
    private String nivelRiesgoArl;

    @Column(name = "cotiza_pension")
    private Boolean cotizaPension;

    @Column(name = "numero_planilla")
    private String numeroPlanilla;

    @Column(name = "dias_cotizados")
    private Integer diasCotizados;

    @Column(name = "valor_cotizado")
    private BigDecimal valorCotizado;

    @Column(name = "valor_salud")
    private BigDecimal valorSalud;

    @Column(name = "valor_pension")
    private BigDecimal valorPension;

    @Column(name = "valor_arl")
    private BigDecimal valorArl;

    @Column(name = "total_contract_value_to_quote")
    private BigDecimal totalContractValueToQuote;

    @Column(name = "total_quote_accumulated")
    private BigDecimal totalQuoteAccumulated;

    // Datos Certificación (Solo Jurídicas)
    @Column(name = "fecha_certificacion")
    private LocalDateTime fechaCertificacion;

    @Column(name = "quien_expide")
    private String quienExpide;

    @Column(name = "numero_identificacion_expide")
    private String numeroIdentificacionExpide;

    @Column(name = "tarjeta_profesional")
    private String tarjetaProfesional;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;
}
