package co.com.interkont.wsmiobra.dto.paymenttracking;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentTrackingContractorSignatureRequestDto {

    @NotNull(message = "El campo Soportes de Cuenta de Cobro es obligatorio.")
    @NotEmpty(message = "Debe cargar al menos un documento en Soportes de Cuenta de Cobro.")
    @Valid
    private List<DocumentDto> accountSupportDocs;

    @NotNull(message = "El campo Soportes de Ejecucion es obligatorio.")
    @NotEmpty(message = "Debe cargar al menos un documento en Soportes de Ejecucion.")
    @Valid
    private List<DocumentDto> executionSupportDocs;

    @NotNull(message = "El campo Informe Firmado es obligatorio.")
    @NotEmpty(message = "Debe cargar al menos un documento en Informe Firmado.")
    @Valid
    private List<DocumentDto> signedReportDocs;

    public List<DocumentDto> getAccountSupportDocs() {
        return accountSupportDocs;
    }

    public void setAccountSupportDocs(List<DocumentDto> accountSupportDocs) {
        this.accountSupportDocs = accountSupportDocs;
    }

    public List<DocumentDto> getExecutionSupportDocs() {
        return executionSupportDocs;
    }

    public void setExecutionSupportDocs(List<DocumentDto> executionSupportDocs) {
        this.executionSupportDocs = executionSupportDocs;
    }

    public List<DocumentDto> getSignedReportDocs() {
        return signedReportDocs;
    }

    public void setSignedReportDocs(List<DocumentDto> signedReportDocs) {
        this.signedReportDocs = signedReportDocs;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class DocumentDto {
        private Integer id;
        private Integer externalDocumentId;

        @NotBlank(message = "El campo Nombre del Documento es obligatorio.")
        private String name;

        @NotBlank(message = "El campo Ruta del Documento es obligatorio.")
        private String path;

        private String uploadedBy;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public Integer getExternalDocumentId() {
            return externalDocumentId;
        }

        public void setExternalDocumentId(Integer externalDocumentId) {
            this.externalDocumentId = externalDocumentId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }

        public String getUploadedBy() {
            return uploadedBy;
        }

        public void setUploadedBy(String uploadedBy) {
            this.uploadedBy = uploadedBy;
        }
    }
}
