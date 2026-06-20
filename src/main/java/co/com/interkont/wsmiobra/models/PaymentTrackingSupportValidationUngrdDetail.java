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
@Table(name = "payment_tracking_support_validation_ungrd_details", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingSupportValidationUngrdDetail {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_support_validation_ungrd_details_id_seq",
        sequenceName = "seguimientos.payment_tracking_support_validation_ungrd_details_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_support_validation_ungrd_details_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "header_id")
    private Integer headerId;

    @Column(name = "rubro_code")
    private String rubroCode;

    @Column(name = "rubro_description")
    private String rubroDescription;

    @Column(name = "budget_use_id")
    private String budgetUseId;

    @Column(name = "budget_use_description")
    private String budgetUseDescription;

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
