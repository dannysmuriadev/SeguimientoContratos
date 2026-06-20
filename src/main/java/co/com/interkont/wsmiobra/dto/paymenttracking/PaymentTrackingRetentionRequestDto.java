package co.com.interkont.wsmiobra.dto.paymenttracking;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentTrackingRetentionRequestDto {

    @NotNull(message = "El campo Ingresos Superan UVT es obligatorio.")
    private Boolean incomeAboveValues;

    @NotNull(message = "El campo Soporte AFC es obligatorio.")
    private Boolean hasAfcSupport;

    @NotNull(message = "El campo Soporte Pension Voluntaria es obligatorio.")
    private Boolean hasVoluntaryPensionSupport;

    @NotNull(message = "El campo Soporte Intereses de Vivienda es obligatorio.")
    private Boolean hasHousingInterestSupport;

    @NotNull(message = "El campo Soporte Medicina Prepagada es obligatorio.")
    private Boolean hasPrepaidMedicineSupport;

    private Boolean dependentChildrenU18;
    private Boolean dependentChildren18To23;
    private Boolean dependentChildrenDisabled;
    private Boolean dependentPartner;
    private Boolean dependentParentsSiblings;
    private String observations;

    public Boolean getIncomeAboveValues() {
        return incomeAboveValues;
    }

    public void setIncomeAboveValues(Boolean incomeAboveValues) {
        this.incomeAboveValues = incomeAboveValues;
    }

    public Boolean getHasAfcSupport() {
        return hasAfcSupport;
    }

    public void setHasAfcSupport(Boolean hasAfcSupport) {
        this.hasAfcSupport = hasAfcSupport;
    }

    public Boolean getHasVoluntaryPensionSupport() {
        return hasVoluntaryPensionSupport;
    }

    public void setHasVoluntaryPensionSupport(Boolean hasVoluntaryPensionSupport) {
        this.hasVoluntaryPensionSupport = hasVoluntaryPensionSupport;
    }

    public Boolean getHasHousingInterestSupport() {
        return hasHousingInterestSupport;
    }

    public void setHasHousingInterestSupport(Boolean hasHousingInterestSupport) {
        this.hasHousingInterestSupport = hasHousingInterestSupport;
    }

    public Boolean getHasPrepaidMedicineSupport() {
        return hasPrepaidMedicineSupport;
    }

    public void setHasPrepaidMedicineSupport(Boolean hasPrepaidMedicineSupport) {
        this.hasPrepaidMedicineSupport = hasPrepaidMedicineSupport;
    }

    public Boolean getDependentChildrenU18() {
        return dependentChildrenU18;
    }

    public void setDependentChildrenU18(Boolean dependentChildrenU18) {
        this.dependentChildrenU18 = dependentChildrenU18;
    }

    public Boolean getDependentChildren18To23() {
        return dependentChildren18To23;
    }

    public void setDependentChildren18To23(Boolean dependentChildren18To23) {
        this.dependentChildren18To23 = dependentChildren18To23;
    }

    public Boolean getDependentChildrenDisabled() {
        return dependentChildrenDisabled;
    }

    public void setDependentChildrenDisabled(Boolean dependentChildrenDisabled) {
        this.dependentChildrenDisabled = dependentChildrenDisabled;
    }

    public Boolean getDependentPartner() {
        return dependentPartner;
    }

    public void setDependentPartner(Boolean dependentPartner) {
        this.dependentPartner = dependentPartner;
    }

    public Boolean getDependentParentsSiblings() {
        return dependentParentsSiblings;
    }

    public void setDependentParentsSiblings(Boolean dependentParentsSiblings) {
        this.dependentParentsSiblings = dependentParentsSiblings;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }
}
