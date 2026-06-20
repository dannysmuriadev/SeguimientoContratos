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
@Table(name = "payment_tracking_supervisor_certification_items", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingSupervisorCertificationItem {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_supervisor_certification_items_id_seq",
        sequenceName = "seguimientos.payment_tracking_supervisor_certification_items_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_supervisor_certification_items_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "report_id")
    private Integer reportId;

    @Column(name = "catalog_id")
    private Integer catalogId;

    @Column(name = "checked")
    private Boolean checked;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_by")
    private String updatedBy;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
