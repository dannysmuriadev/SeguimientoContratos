package co.com.interkont.wsmiobra.models;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

/**
 * Read-only mapping of {@code public.modificacioncontrato}. Physical column names stay as in PostgreSQL;
 * Java fields use English. No {@code @GeneratedValue}: this layer does not insert rows.
 */
@Entity
@Table(name = "modificacioncontrato", schema = "public")
@Getter
@Setter
public class ContractModification {

    @Id
    @Column(name = "oidmodificacion")
    private Integer id;

    @Column(name = "intidcontrato", nullable = false)
    private Integer contractId;

    @Column(name = "datefechafinalizacion")
    private LocalDate finalizationDate;

    @Column(name = "strrazonmodificacion", nullable = false)
    private String modificationReason;

    @Column(name = "numvlrnuevo", nullable = false, precision = 20, scale = 6)
    private BigDecimal newValue;

    @Column(name = "boolestado", nullable = false)
    private Boolean state;

    @Column(name = "intcedula", nullable = false)
    private Long idDocumentNumber;

    @Column(name = "numrecursospropios", precision = 20, scale = 6)
    private BigDecimal ownResourcesAmount;

    @Column(name = "numrecursosch", precision = 20, scale = 6)
    private BigDecimal chResourcesAmount;

    @Column(name = "numrecursostercero", precision = 20, scale = 6)
    private BigDecimal thirdPartyResourcesAmount;

    @Column(name = "datefecharegistro", nullable = false)
    private LocalDateTime registeredAt;

    @Column(name = "datefechamodificacionseleccionada", nullable = false)
    private LocalDate selectedModificationDate;

    @Column(name = "strnombre")
    private String displayName;

    @Column(name = "datefechaini")
    private LocalDate periodStartDate;

    @Column(name = "datefechafin")
    private LocalDate periodEndDate;

    @Column(name = "strnumcontrato")
    private String contractNumber;

    @Column(name = "numvlrcontrato", precision = 20, scale = 6)
    private BigDecimal contractValue;

    @Column(name = "intentidad")
    private Long entityId;

    @Column(name = "intidformapago")
    private Integer paymentFormId;

    @Column(name = "datefechacreacion")
    private LocalDateTime createdAt;

    @Column(name = "datefechamodificacion")
    private LocalDateTime modifiedAt;

    @Column(name = "textobjeto")
    private String objectDescription;

    @Column(name = "datefechaultimaprorroga")
    private LocalDate lastExtensionDate;

    @Column(name = "intduraciondias")
    private Integer durationDays;

    @Column(name = "numcargofiduciario")
    private Integer fiduciaryOfficeNumber;

    @Column(name = "inttipoestadoobra")
    private Integer workStateTypeId;

    @Column(name = "inttipocontrato")
    private Integer contractTypeId;

    @Column(name = "intcodigocontratista")
    private Integer contractorCode;

    @Column(name = "intusumodificacion")
    private Integer lastModifiedByUserId;

    @Column(name = "intusucreacion")
    private Integer createdByUserId;

    @Column(name = "intidtipocontratoconsultoria")
    private Integer consultingContractTypeId;

    @Column(name = "fk_intidcontrato")
    private Integer linkedContractId;

    @Column(name = "numvlrsumahijos", precision = 20, scale = 6)
    private BigDecimal childrenTotalAmount;

    @Column(name = "booltipocontratoconvenio")
    private Boolean agreementContractType;

    @Column(name = "booleantienehijos")
    private Boolean hasChildren;

    @Column(name = "intidperiodoevento")
    private Integer eventPeriodId;

    @Column(name = "intcantproyectos")
    private Integer projectCount;

    @Column(name = "numnuevorecursospropios", precision = 20, scale = 6)
    private BigDecimal newOwnResourcesAmount;

    @Column(name = "numnuevorecursostercero", precision = 20, scale = 6)
    private BigDecimal newThirdPartyResourcesAmount;

    @Column(name = "numnuevorecursosch", precision = 20, scale = 6)
    private BigDecimal newChResourcesAmount;

    @Column(name = "strformapagoadicion")
    private String additionalPaymentFormDescription;

    @Column(name = "strformapagocesion")
    private String assignmentPaymentFormDescription;

    @Column(name = "strtipocesion", length = 64)
    private String assignmentType;

    @Column(name = "strtipomodificacion", length = 32)
    private String modificationTypeCode;

    @Column(name = "intentidadcesionario")
    private Integer assigneeEntityId;

    @Column(name = "strnombrecesionarioecon")
    private String assigneeEconomicName;

    @Column(name = "stridentificacioncesionarioecon", length = 64)
    private String assigneeEconomicIdentification;

    @Column(name = "intentidadcedente")
    private Integer assignorEntityId;

    @Column(name = "strnombrecedente")
    private String assignorName;

    @Column(name = "stridentificacioncedente", length = 64)
    private String assignorIdentification;

    @Column(name = "datefechasuscripcionterminacion")
    private LocalDate terminationSubscriptionDate;

    @Column(name = "datefechaterminacionanticipada")
    private LocalDate earlyTerminationDate;

    @Column(name = "numvalorejecutadoterminacion", precision = 20, scale = 6)
    private BigDecimal executedTerminationAmount;
}
