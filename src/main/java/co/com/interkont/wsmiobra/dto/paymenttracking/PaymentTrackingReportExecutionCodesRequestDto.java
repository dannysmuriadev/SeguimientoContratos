package co.com.interkont.wsmiobra.dto.paymenttracking;

import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.databind.JsonNode;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentTrackingReportExecutionCodesRequestDto {

    @Size(max = 255, message = "exeCode no puede superar 255 caracteres.")
    private String exeCode;

    @JsonIgnore
    private boolean exeCodePresent;

    @Size(max = 255, message = "signatureCode no puede superar 255 caracteres.")
    private String signatureCode;

    @JsonIgnore
    private boolean signatureCodePresent;

    private JsonNode respuestaAutorizacionFirma;

    @JsonIgnore
    private boolean respuestaAutorizacionFirmaPresent;

    private JsonNode respuestaEjecucionFirma;

    @JsonIgnore
    private boolean respuestaEjecucionFirmaPresent;

    @JsonSetter("exeCode")
    public void setExeCode(String exeCode) {
        this.exeCode = exeCode;
        this.exeCodePresent = true;
    }

    public String getExeCode() {
        return exeCode;
    }

    public boolean isExeCodePresent() {
        return exeCodePresent;
    }

    @JsonSetter("signatureCode")
    public void setSignatureCode(String signatureCode) {
        this.signatureCode = signatureCode;
        this.signatureCodePresent = true;
    }

    public String getSignatureCode() {
        return signatureCode;
    }

    public boolean isSignatureCodePresent() {
        return signatureCodePresent;
    }

    @JsonSetter("respuestaAutorizacionFirma")
    public void setRespuestaAutorizacionFirma(JsonNode respuestaAutorizacionFirma) {
        this.respuestaAutorizacionFirma = respuestaAutorizacionFirma;
        this.respuestaAutorizacionFirmaPresent = true;
    }

    public JsonNode getRespuestaAutorizacionFirma() {
        return respuestaAutorizacionFirma;
    }

    public boolean isRespuestaAutorizacionFirmaPresent() {
        return respuestaAutorizacionFirmaPresent;
    }

    @JsonSetter("respuestaEjecucionFirma")
    public void setRespuestaEjecucionFirma(JsonNode respuestaEjecucionFirma) {
        this.respuestaEjecucionFirma = respuestaEjecucionFirma;
        this.respuestaEjecucionFirmaPresent = true;
    }

    public JsonNode getRespuestaEjecucionFirma() {
        return respuestaEjecucionFirma;
    }

    public boolean isRespuestaEjecucionFirmaPresent() {
        return respuestaEjecucionFirmaPresent;
    }
}
