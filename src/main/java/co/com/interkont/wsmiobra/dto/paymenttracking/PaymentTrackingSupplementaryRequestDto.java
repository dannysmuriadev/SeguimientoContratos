package co.com.interkont.wsmiobra.dto.paymenttracking;

import java.math.BigDecimal;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentTrackingSupplementaryRequestDto {

    @NotNull(message = "El campo Afiliado a Caja de Empleados es obligatorio.")
    private Boolean isEmployeesFundAffiliate;

    @NotNull(message = "El campo Embargos Vigentes es obligatorio.")
    private Boolean hasCurrentEmbargoes;

    private String certifiedPeriodObservations;
    private Boolean authorizeDiscount;
    private BigDecimal discountValue;
    private Boolean registerSupervisionSupport;
    private String relevantTopics;
    private String embargoDetail;

    @Valid
    private List<SupportItemDto> supervisionSupports;

    public Boolean getIsEmployeesFundAffiliate() {
        return isEmployeesFundAffiliate;
    }

    public void setIsEmployeesFundAffiliate(Boolean isEmployeesFundAffiliate) {
        this.isEmployeesFundAffiliate = isEmployeesFundAffiliate;
    }

    public Boolean getHasCurrentEmbargoes() {
        return hasCurrentEmbargoes;
    }

    public void setHasCurrentEmbargoes(Boolean hasCurrentEmbargoes) {
        this.hasCurrentEmbargoes = hasCurrentEmbargoes;
    }

    public String getCertifiedPeriodObservations() {
        return certifiedPeriodObservations;
    }

    public void setCertifiedPeriodObservations(String certifiedPeriodObservations) {
        this.certifiedPeriodObservations = certifiedPeriodObservations;
    }

    public Boolean getAuthorizeDiscount() {
        return authorizeDiscount;
    }

    public void setAuthorizeDiscount(Boolean authorizeDiscount) {
        this.authorizeDiscount = authorizeDiscount;
    }

    public BigDecimal getDiscountValue() {
        return discountValue;
    }

    public void setDiscountValue(BigDecimal discountValue) {
        this.discountValue = discountValue;
    }

    public Boolean getRegisterSupervisionSupport() {
        return registerSupervisionSupport;
    }

    public void setRegisterSupervisionSupport(Boolean registerSupervisionSupport) {
        this.registerSupervisionSupport = registerSupervisionSupport;
    }

    public String getRelevantTopics() {
        return relevantTopics;
    }

    public void setRelevantTopics(String relevantTopics) {
        this.relevantTopics = relevantTopics;
    }

    public String getEmbargoDetail() {
        return embargoDetail;
    }

    public void setEmbargoDetail(String embargoDetail) {
        this.embargoDetail = embargoDetail;
    }

    public List<SupportItemDto> getSupervisionSupports() {
        return supervisionSupports;
    }

    public void setSupervisionSupports(List<SupportItemDto> supervisionSupports) {
        this.supervisionSupports = supervisionSupports;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class SupportItemDto {
        private String id;

        @NotBlank(message = "El campo Numero de Contrato es obligatorio.")
        private String contractNo;

        @NotBlank(message = "El campo Nombre del Contratista es obligatorio.")
        private String contractorName;

        @NotNull(message = "El campo Valor es obligatorio.")
        @Min(value = 0, message = "El campo Valor debe ser mayor o igual a 0.")
        private BigDecimal value;

        @NotBlank(message = "El campo Estado es obligatorio.")
        private String state;

        @Min(value = 0, message = "El campo Porcentaje de Ejecucion Fisica debe ser mayor o igual a 0.")
        @Max(value = 100, message = "El campo Porcentaje de Ejecucion Fisica debe ser menor o igual a 100.")
        private BigDecimal physExecution;

        @Min(value = 0, message = "El campo Porcentaje de Ejecucion Financiera debe ser mayor o igual a 0.")
        @Max(value = 100, message = "El campo Porcentaje de Ejecucion Financiera debe ser menor o igual a 100.")
        private BigDecimal finExecution;

        private String observations;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getContractNo() {
            return contractNo;
        }

        public void setContractNo(String contractNo) {
            this.contractNo = contractNo;
        }

        public String getContractorName() {
            return contractorName;
        }

        public void setContractorName(String contractorName) {
            this.contractorName = contractorName;
        }

        public BigDecimal getValue() {
            return value;
        }

        public void setValue(BigDecimal value) {
            this.value = value;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public BigDecimal getPhysExecution() {
            return physExecution;
        }

        public void setPhysExecution(BigDecimal physExecution) {
            this.physExecution = physExecution;
        }

        public BigDecimal getFinExecution() {
            return finExecution;
        }

        public void setFinExecution(BigDecimal finExecution) {
            this.finExecution = finExecution;
        }

        public String getObservations() {
            return observations;
        }

        public void setObservations(String observations) {
            this.observations = observations;
        }
    }
}
