package co.com.interkont.wsmiobra.dto.paymenttracking;

import java.math.BigDecimal;

import javax.validation.constraints.AssertTrue;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentTrackingPilaRequestDto {

    private BigDecimal feesValue;
    private BigDecimal calculatedIbc;
    private String arlRiskLevel;
    private Boolean pensionContribution;
    private String sheetNumber;
    private Integer daysContributed;
    private BigDecimal contributedValue;
    private BigDecimal healthValue;
    private BigDecimal pensionValue;
    private BigDecimal arlValue;

    private BigDecimal totalContractValueToQuote;
    private BigDecimal totalQuoteAccumulated;

    private String certDate;
    private String certIssuer;
    private String certIssuerId;
    private String certCardId;

    @AssertTrue(message = "Debe diligenciar los campos obligatorios de PILA para persona natural o juridica.")
    public boolean isValidRequiredFieldsSet() {
        return hasNaturalRequiredFields() || hasJuridicalRequiredFields();
    }

    private boolean hasNaturalRequiredFields() {
        return feesValue != null
                && calculatedIbc != null
                && notBlank(arlRiskLevel)
                && pensionContribution != null
                && notBlank(sheetNumber)
                && daysContributed != null
                && contributedValue != null
                && healthValue != null
                && pensionValue != null
                && arlValue != null;
    }

    private boolean hasJuridicalRequiredFields() {
        return notBlank(certDate) && notBlank(certIssuer) && notBlank(certIssuerId);
    }

    private boolean notBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public BigDecimal getFeesValue() {
        return feesValue;
    }

    public void setFeesValue(BigDecimal feesValue) {
        this.feesValue = feesValue;
    }

    public BigDecimal getCalculatedIbc() {
        return calculatedIbc;
    }

    public void setCalculatedIbc(BigDecimal calculatedIbc) {
        this.calculatedIbc = calculatedIbc;
    }

    public String getArlRiskLevel() {
        return arlRiskLevel;
    }

    public void setArlRiskLevel(String arlRiskLevel) {
        this.arlRiskLevel = arlRiskLevel;
    }

    public Boolean getPensionContribution() {
        return pensionContribution;
    }

    public void setPensionContribution(Boolean pensionContribution) {
        this.pensionContribution = pensionContribution;
    }

    public String getSheetNumber() {
        return sheetNumber;
    }

    public void setSheetNumber(String sheetNumber) {
        this.sheetNumber = sheetNumber;
    }

    public Integer getDaysContributed() {
        return daysContributed;
    }

    public void setDaysContributed(Integer daysContributed) {
        this.daysContributed = daysContributed;
    }

    public BigDecimal getContributedValue() {
        return contributedValue;
    }

    public void setContributedValue(BigDecimal contributedValue) {
        this.contributedValue = contributedValue;
    }

    public BigDecimal getHealthValue() {
        return healthValue;
    }

    public void setHealthValue(BigDecimal healthValue) {
        this.healthValue = healthValue;
    }

    public BigDecimal getPensionValue() {
        return pensionValue;
    }

    public void setPensionValue(BigDecimal pensionValue) {
        this.pensionValue = pensionValue;
    }

    public BigDecimal getArlValue() {
        return arlValue;
    }

    public void setArlValue(BigDecimal arlValue) {
        this.arlValue = arlValue;
    }

    public BigDecimal getTotalContractValueToQuote() {
        return totalContractValueToQuote;
    }

    public void setTotalContractValueToQuote(BigDecimal totalContractValueToQuote) {
        this.totalContractValueToQuote = totalContractValueToQuote;
    }

    public BigDecimal getTotalQuoteAccumulated() {
        return totalQuoteAccumulated;
    }

    public void setTotalQuoteAccumulated(BigDecimal totalQuoteAccumulated) {
        this.totalQuoteAccumulated = totalQuoteAccumulated;
    }

    public String getCertDate() {
        return certDate;
    }

    public void setCertDate(String certDate) {
        this.certDate = certDate;
    }

    public String getCertIssuer() {
        return certIssuer;
    }

    public void setCertIssuer(String certIssuer) {
        this.certIssuer = certIssuer;
    }

    public String getCertIssuerId() {
        return certIssuerId;
    }

    public void setCertIssuerId(String certIssuerId) {
        this.certIssuerId = certIssuerId;
    }

    public String getCertCardId() {
        return certCardId;
    }

    public void setCertCardId(String certCardId) {
        this.certCardId = certCardId;
    }
}
