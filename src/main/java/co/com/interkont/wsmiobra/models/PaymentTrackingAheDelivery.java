package co.com.interkont.wsmiobra.models;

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
@Table(name = "payment_tracking_step_ahe_deliveries", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingAheDelivery {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_step_ahe_deliveries_id_seq",
        sequenceName = "seguimientos.payment_tracking_step_ahe_deliveries_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_step_ahe_deliveries_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "ahe_execution_id")
    private Integer aheExecutionId;

    @Column(name = "actividad_kit")
    private String actividadKit;

    @Column(name = "departamento")
    private String departamento;

    @Column(name = "municipio")
    private String municipio;

    @Column(name = "cantidad")
    private Integer cantidad;
}
