package co.com.interkont.wsmiobra.models;

import java.time.LocalDate;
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
@Table(name = "payment_tracking_step_supervisor_certification", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingStepSupervisorCertification {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_step_supervisor_certification_id_seq",
        sequenceName = "seguimientos.payment_tracking_step_supervisor_certification_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_step_supervisor_certification_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "report_id")
    private Integer reportId;

    @Column(name = "estado_certificacion")
    private String estadoCertificacion;

    @Column(name = "archivo_supervisor")
    private String archivoSupervisor;

    @Column(name = "archivo_supervisor_id")
    private Integer archivoSupervisorId;

    @Column(name = "comentarios_finales")
    private String comentariosFinales;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;
}
