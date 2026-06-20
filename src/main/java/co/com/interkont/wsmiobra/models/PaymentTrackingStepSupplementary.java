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
@Table(name = "payment_tracking_step_supplementary", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingStepSupplementary {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_step_supplementary_id_seq",
        sequenceName = "seguimientos.payment_tracking_step_supplementary_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_step_supplementary_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "report_id")
    private Integer reportId;

    @Column(name = "es_afiliado_caja_empleados")
    private Boolean esAfiliadoCajaEmpleados;

    @Column(name = "tiene_embargos_vigentes")
    private Boolean tieneEmbargosVigentes;

    @Column(name = "autoriza_descuento")
    private Boolean autorizaDescuento;

    @Column(name = "valor_descuento")
    private BigDecimal valorDescuento;

    @Column(name = "registra_apoyo_supervision")
    private Boolean registraApoyoSupervision;

    @Column(name = "temas_relevantes")
    private String temasRelevantes;

    @Column(name = "detalle_embargo")
    private String detalleEmbargo;

    @Column(name = "observaciones_periodo_certificado")
    private String observacionesPeriodoCertificado;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;
}
