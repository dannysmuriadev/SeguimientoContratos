package co.com.interkont.wsmiobra.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.interkont.wsmiobra.businnes.PaymentTrackingSupervisorCertificationsListsBusinnes;
import io.swagger.annotations.Api;

@RestController
@RequestMapping(value = "/api/v1/payment-tracking/lists/supervisor-certifications")
@Api(value = "Payment Tracking Supervisor Certifications Lists", consumes = "application/json", produces = "application/json", tags = {
        "Payment Tracking Supervisor Certifications Lists" })
public class PaymentTrackingSupervisorCertificationsListsApi {

    @Autowired
    private PaymentTrackingSupervisorCertificationsListsBusinnes businnes;

    @GetMapping(value = "/catalog")
    public ResponseEntity<?> getCatalog() {
        return businnes.getSupervisorCertificationCatalog();
    }
}
