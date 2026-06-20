package co.com.interkont.wsmiobra.dto.paymenttracking;

import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentTrackingSupportValidationRequestDto {

    private String updatedBy;
    private String action;

    @NotNull(message = "El campo Tipo de Apoyo Actual es obligatorio.")
    private Integer currentSupportTypeId;

    @NotNull(message = "El campo Tercero Actual es obligatorio.")
    private Integer currentThirdPartyId;

    private String unitExecutor;
    private List<Map<String, Object>> administrativeDetails;
    private List<Map<String, Object>> ungrdDetails;
    private List<Map<String, Object>> spgrDetails;
    private List<Map<String, Object>> supportApprovals;

    private String approvalStatus;
    private String status;
    private String validationStatus;
    private Boolean approved;
    private String observation;
    private String comments;
    private String observations;
    private Boolean sendToSupervisor;

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public Integer getCurrentSupportTypeId() {
        return currentSupportTypeId;
    }

    public void setCurrentSupportTypeId(Integer currentSupportTypeId) {
        this.currentSupportTypeId = currentSupportTypeId;
    }

    public Integer getCurrentThirdPartyId() {
        return currentThirdPartyId;
    }

    public void setCurrentThirdPartyId(Integer currentThirdPartyId) {
        this.currentThirdPartyId = currentThirdPartyId;
    }

    public String getUnitExecutor() {
        return unitExecutor;
    }

    public void setUnitExecutor(String unitExecutor) {
        this.unitExecutor = unitExecutor;
    }

    public List<Map<String, Object>> getAdministrativeDetails() {
        return administrativeDetails;
    }

    public void setAdministrativeDetails(List<Map<String, Object>> administrativeDetails) {
        this.administrativeDetails = administrativeDetails;
    }

    public List<Map<String, Object>> getUngrdDetails() {
        return ungrdDetails;
    }

    public void setUngrdDetails(List<Map<String, Object>> ungrdDetails) {
        this.ungrdDetails = ungrdDetails;
    }

    public List<Map<String, Object>> getSpgrDetails() {
        return spgrDetails;
    }

    public void setSpgrDetails(List<Map<String, Object>> spgrDetails) {
        this.spgrDetails = spgrDetails;
    }

    public List<Map<String, Object>> getSupportApprovals() {
        return supportApprovals;
    }

    public void setSupportApprovals(List<Map<String, Object>> supportApprovals) {
        this.supportApprovals = supportApprovals;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getValidationStatus() {
        return validationStatus;
    }

    public void setValidationStatus(String validationStatus) {
        this.validationStatus = validationStatus;
    }

    public Boolean getApproved() {
        return approved;
    }

    public void setApproved(Boolean approved) {
        this.approved = approved;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public Boolean getSendToSupervisor() {
        return sendToSupervisor;
    }

    public void setSendToSupervisor(Boolean sendToSupervisor) {
        this.sendToSupervisor = sendToSupervisor;
    }
}
