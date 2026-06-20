package co.com.interkont.wsmiobra.dto.paymenttracking;

import java.math.BigDecimal;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentTrackingTrackingRequestDto {

    @NotBlank(message = "El campo Fecha de Inicio es obligatorio.")
    private String startDate;

    @NotBlank(message = "El campo Fecha de Fin es obligatorio.")
    private String endDate;

    @NotBlank(message = "El campo Tipo de Pago es obligatorio.")
    private String paymentType;

    @NotNull(message = "El campo Número de Pago es obligatorio.")
    private Integer paymentNumber;

    @NotBlank(message = "El campo Total de Pagos es obligatorio.")
    private String paymentTotal;

    @NotNull(message = "El campo Valor a Pagar es obligatorio.")
    private BigDecimal paymentValue;

    private Boolean modifyRetentionDecl;
    private Boolean isElectronicBiller;
    private String invoiceNumber;
    private String invoiceDate;
    private BigDecimal invoiceIva;
    private Boolean hasRetegarantia;
    private BigDecimal retegarantiaValue;
    private BigDecimal retegarantiaPercent;
    private String ratificationNumber;

    @Valid
    private List<TrackingExecutionLocationDto> executionLocations;

    @Valid
    private List<TrackingObligationDto> obligations;

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public Integer getPaymentNumber() {
        return paymentNumber;
    }

    public void setPaymentNumber(Integer paymentNumber) {
        this.paymentNumber = paymentNumber;
    }

    public String getPaymentTotal() {
        return paymentTotal;
    }

    public void setPaymentTotal(String paymentTotal) {
        this.paymentTotal = paymentTotal;
    }

    public BigDecimal getPaymentValue() {
        return paymentValue;
    }

    public void setPaymentValue(BigDecimal paymentValue) {
        this.paymentValue = paymentValue;
    }

    public Boolean getModifyRetentionDecl() {
        return modifyRetentionDecl;
    }

    public void setModifyRetentionDecl(Boolean modifyRetentionDecl) {
        this.modifyRetentionDecl = modifyRetentionDecl;
    }

    public Boolean getIsElectronicBiller() {
        return isElectronicBiller;
    }

    public void setIsElectronicBiller(Boolean isElectronicBiller) {
        this.isElectronicBiller = isElectronicBiller;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(String invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public BigDecimal getInvoiceIva() {
        return invoiceIva;
    }

    public void setInvoiceIva(BigDecimal invoiceIva) {
        this.invoiceIva = invoiceIva;
    }

    public Boolean getHasRetegarantia() {
        return hasRetegarantia;
    }

    public void setHasRetegarantia(Boolean hasRetegarantia) {
        this.hasRetegarantia = hasRetegarantia;
    }

    public BigDecimal getRetegarantiaValue() {
        return retegarantiaValue;
    }

    public void setRetegarantiaValue(BigDecimal retegarantiaValue) {
        this.retegarantiaValue = retegarantiaValue;
    }

    public BigDecimal getRetegarantiaPercent() {
        return retegarantiaPercent;
    }

    public void setRetegarantiaPercent(BigDecimal retegarantiaPercent) {
        this.retegarantiaPercent = retegarantiaPercent;
    }

    public String getRatificationNumber() {
        return ratificationNumber;
    }

    public void setRatificationNumber(String ratificationNumber) {
        this.ratificationNumber = ratificationNumber;
    }

    public List<TrackingExecutionLocationDto> getExecutionLocations() {
        return executionLocations;
    }

    public void setExecutionLocations(List<TrackingExecutionLocationDto> executionLocations) {
        this.executionLocations = executionLocations;
    }

    public List<TrackingObligationDto> getObligations() {
        return obligations;
    }

    public void setObligations(List<TrackingObligationDto> obligations) {
        this.obligations = obligations;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class TrackingExecutionLocationDto {
        private String contractId;
        private String department;
        private String municipality;
        private BigDecimal percentage;

        public String getContractId() {
            return contractId;
        }

        public void setContractId(String contractId) {
            this.contractId = contractId;
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }

        public String getMunicipality() {
            return municipality;
        }

        public void setMunicipality(String municipality) {
            this.municipality = municipality;
        }

        public BigDecimal getPercentage() {
            return percentage;
        }

        public void setPercentage(BigDecimal percentage) {
            this.percentage = percentage;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class TrackingObligationDto {
        private String description;
        private String activity;
        private String support;
        private Boolean completed;
        private Integer percentage;
        private Integer order;

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getActivity() {
            return activity;
        }

        public void setActivity(String activity) {
            this.activity = activity;
        }

        public String getSupport() {
            return support;
        }

        public void setSupport(String support) {
            this.support = support;
        }

        public Boolean getCompleted() {
            return completed;
        }

        public void setCompleted(Boolean completed) {
            this.completed = completed;
        }

        public Integer getPercentage() {
            return percentage;
        }

        public void setPercentage(Integer percentage) {
            this.percentage = percentage;
        }

        public Integer getOrder() {
            return order;
        }

        public void setOrder(Integer order) {
            this.order = order;
        }
    }
}
