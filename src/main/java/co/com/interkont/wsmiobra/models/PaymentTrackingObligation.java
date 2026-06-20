package co.com.interkont.wsmiobra.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "payment_tracking_obligations", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingObligation {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_obligations_id_seq",
        sequenceName = "seguimientos.payment_tracking_obligations_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_obligations_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "tracking_id")
    private Integer trackingId;

    @Column(name = "report_id")
    private Integer reportId;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "actividad")
    private String actividad;

    @Column(name = "soporte")
    private String soporte;

    @Column(name = "completado")
    private Boolean completado;

    @Column(name = "porcentaje")
    private Integer porcentaje;

    @Column(name = "orden")
    private Integer orden;

    @Transient
    @JsonProperty("description")
    public String getDescription() {
        return descripcion;
    }

    @Transient
    @JsonProperty("activity")
    public String getActivity() {
        return actividad;
    }

    @Transient
    @JsonProperty("support")
    public String getSupport() {
        return soporte;
    }

    @Transient
    @JsonProperty("completed")
    public Boolean getCompleted() {
        return completado;
    }

    @Transient
    @JsonProperty("percentage")
    public Integer getPercentage() {
        return porcentaje;
    }
}
