package co.com.interkont.wsmiobra.dto.paymenttracking;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentTrackingContractorSupportDocsRequestDto {

    @NotNull(message = "El campo Soportes de Cuenta de Cobro es obligatorio.")
    @NotEmpty(message = "Debe cargar al menos un documento en Soportes de Cuenta de Cobro.")
    @Valid
    private List<PaymentTrackingContractorSignatureRequestDto.DocumentDto> accountSupportDocs;

    @NotNull(message = "El campo Soportes de Ejecucion es obligatorio.")
    @NotEmpty(message = "Debe cargar al menos un documento en Soportes de Ejecucion.")
    @Valid
    private List<PaymentTrackingContractorSignatureRequestDto.DocumentDto> executionSupportDocs;

    public List<PaymentTrackingContractorSignatureRequestDto.DocumentDto> getAccountSupportDocs() {
        return accountSupportDocs;
    }

    public void setAccountSupportDocs(List<PaymentTrackingContractorSignatureRequestDto.DocumentDto> accountSupportDocs) {
        this.accountSupportDocs = accountSupportDocs;
    }

    public List<PaymentTrackingContractorSignatureRequestDto.DocumentDto> getExecutionSupportDocs() {
        return executionSupportDocs;
    }

    public void setExecutionSupportDocs(List<PaymentTrackingContractorSignatureRequestDto.DocumentDto> executionSupportDocs) {
        this.executionSupportDocs = executionSupportDocs;
    }
}
