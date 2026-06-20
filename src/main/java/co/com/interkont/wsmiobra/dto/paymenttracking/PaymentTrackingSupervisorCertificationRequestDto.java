package co.com.interkont.wsmiobra.dto.paymenttracking;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentTrackingSupervisorCertificationRequestDto {

    @NotBlank(message = "El campo Estado de Certificacion es obligatorio.")
    private String certificationStatus;

    private String supervisorFile;
    private Integer supervisorFileId;
    private String finalComments;

    @NotNull(message = "El campo Items de Certificacion es obligatorio.")
    @NotEmpty(message = "Debe incluir al menos un item de certificacion.")
    @Valid
    private List<CertificationItemDto> certificationItems;

    public String getCertificationStatus() {
        return certificationStatus;
    }

    public void setCertificationStatus(String certificationStatus) {
        this.certificationStatus = certificationStatus;
    }

    public String getSupervisorFile() {
        return supervisorFile;
    }

    public void setSupervisorFile(String supervisorFile) {
        this.supervisorFile = supervisorFile;
    }

    public Integer getSupervisorFileId() {
        return supervisorFileId;
    }

    public void setSupervisorFileId(Integer supervisorFileId) {
        this.supervisorFileId = supervisorFileId;
    }

    public String getFinalComments() {
        return finalComments;
    }

    public void setFinalComments(String finalComments) {
        this.finalComments = finalComments;
    }

    public List<CertificationItemDto> getCertificationItems() {
        return certificationItems;
    }

    public void setCertificationItems(List<CertificationItemDto> certificationItems) {
        this.certificationItems = certificationItems;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CertificationItemDto {
        @NotNull(message = "El campo ID del Catalogo es obligatorio.")
        private Integer catalogId;

        @NotNull(message = "El campo Checked es obligatorio.")
        private Boolean checked;

        public Integer getCatalogId() {
            return catalogId;
        }

        public void setCatalogId(Integer catalogId) {
            this.catalogId = catalogId;
        }

        public Boolean getChecked() {
            return checked;
        }

        public void setChecked(Boolean checked) {
            this.checked = checked;
        }
    }
}
