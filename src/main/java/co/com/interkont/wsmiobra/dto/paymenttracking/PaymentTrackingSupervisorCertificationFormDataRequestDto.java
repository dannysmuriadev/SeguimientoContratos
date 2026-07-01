package co.com.interkont.wsmiobra.dto.paymenttracking;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentTrackingSupervisorCertificationFormDataRequestDto {

    private String finalComments;

    @NotNull(message = "El campo Items de Certificacion es obligatorio.")
    @NotEmpty(message = "Debe incluir al menos un item de certificacion.")
    @Valid
    private List<PaymentTrackingSupervisorCertificationRequestDto.CertificationItemDto> certificationItems;

    public String getFinalComments() {
        return finalComments;
    }

    public void setFinalComments(String finalComments) {
        this.finalComments = finalComments;
    }

    public List<PaymentTrackingSupervisorCertificationRequestDto.CertificationItemDto> getCertificationItems() {
        return certificationItems;
    }

    public void setCertificationItems(
            List<PaymentTrackingSupervisorCertificationRequestDto.CertificationItemDto> certificationItems) {
        this.certificationItems = certificationItems;
    }
}
