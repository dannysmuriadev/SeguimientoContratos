package co.com.interkont.wsmiobra.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.interkont.wsmiobra.businnes.PaymentTrackingDocumentsZipBusinnes;
import io.swagger.annotations.Api;

@RestController
@RequestMapping(value = "/api/v1/payment-tracking")
@Api(value = "Payment Tracking Documents ZIP", consumes = "application/json", produces = "application/json", tags = {
        "Payment Tracking Documents ZIP" })
public class PaymentTrackingDocumentsZipApi {

    @Autowired
    private PaymentTrackingDocumentsZipBusinnes businnes;

    @GetMapping(value = "/reports/{reportId}/contractor-signature/documents/zip")
    public ResponseEntity<?> downloadContractorDocumentsZip(@PathVariable("reportId") Integer reportId) {
        return businnes.downloadContractorDocumentsZip(reportId);
    }
}
