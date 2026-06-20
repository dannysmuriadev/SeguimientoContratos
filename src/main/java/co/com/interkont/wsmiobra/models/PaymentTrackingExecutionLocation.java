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
@Table(name = "payment_tracking_execution_locations", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingExecutionLocation {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_execution_locations_id_seq",
        sequenceName = "seguimientos.payment_tracking_execution_locations_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_execution_locations_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "tracking_id")
    private Integer trackingId;

    @Column(name = "contrato_id")
    private String contratoId;

    @Column(name = "departamento")
    private String departamento;

    @Column(name = "municipio")
    private String municipio;

    @Column(name = "porcentaje_inversion")
    private BigDecimal porcentajeInversion;
}
