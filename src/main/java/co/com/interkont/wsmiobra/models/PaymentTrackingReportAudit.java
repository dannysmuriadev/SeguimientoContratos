package co.com.interkont.wsmiobra.models;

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
@Table(name = "payment_tracking_reports_audit", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingReportAudit {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_reports_audit_id_seq",
        sequenceName = "seguimientos.payment_tracking_reports_audit_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_reports_audit_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "report_id")
    private Integer reportId;

    @Column(name = "uniquecode")
    private String uniquecode;

    @Column(name = "fecha_hora")
    private LocalDateTime fechaHora;
}
