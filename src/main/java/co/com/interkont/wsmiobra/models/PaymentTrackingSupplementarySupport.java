package co.com.interkont.wsmiobra.models;

import java.math.BigDecimal;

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
@Table(name = "payment_tracking_supplementary_supports", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingSupplementarySupport {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_supplementary_supports_id_seq",
        sequenceName = "seguimientos.payment_tracking_supplementary_supports_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_supplementary_supports_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "supplementary_id")
    private Integer supplementaryId;

    @Column(name = "numero_contrato")
    private String numeroContrato;

    @Column(name = "nombre_contratista")
    private String nombreContratista;

    @Column(name = "valor")
    private BigDecimal valor;

    @Column(name = "estado")
    private String estado;

    @Column(name = "porcentaje_ejecucion_fisica")
    private BigDecimal porcentajeEjecucionFisica;

    @Column(name = "porcentaje_ejecucion_financiera")
    private BigDecimal porcentajeEjecucionFinanciera;

    @Column(name = "observaciones")
    private String observaciones;
}
