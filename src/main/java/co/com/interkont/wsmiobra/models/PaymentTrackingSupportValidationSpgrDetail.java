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
@Table(name = "payment_tracking_support_validation_spgr_details", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingSupportValidationSpgrDetail {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_support_validation_spgr_details_id_seq",
        sequenceName = "seguimientos.payment_tracking_support_validation_spgr_details_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_support_validation_spgr_details_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "header_id")
    private Integer headerId;

    @Column(name = "bpin_code")
    private String bpinCode;

    @Column(name = "bpin_description")
    private String bpinDescription;

    @Column(name = "obligated_value")
    private BigDecimal obligatedValue;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_by")
    private String updatedBy;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
