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
@Table(name = "payment_tracking_catalog_supervisor_certifications", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingCatalogSupervisorCertification {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_catalog_supervisor_certifications_id_seq",
        sequenceName = "seguimientos.payment_tracking_catalog_supervisor_certifications_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_catalog_supervisor_certifications_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "item_number")
    private Integer itemNumber;

    @Column(name = "certification_text")
    private String certificationText;

    @Column(name = "applies_all_contracts")
    private Boolean appliesAllContracts;

    @Column(name = "requires_professional_services")
    private Boolean requiresProfessionalServices;

    @Column(name = "payment_phase")
    private String paymentPhase;

    @Column(name = "display_order")
    private Integer displayOrder;

    @Column(name = "active")
    private Boolean active;
}
