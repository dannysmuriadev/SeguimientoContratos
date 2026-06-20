package co.com.interkont.wsmiobra.api;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.interkont.wsmiobra.businnes.PaymentTrackingInitializerBusinnes;
import co.com.interkont.wsmiobra.businnes.PaymentTrackingListsBusinnes;
import io.swagger.annotations.Api;

@RestController
@RequestMapping(value = "/api/v1/payment-tracking/lists")
@Api(value = "Payment Tracking Lists", consumes = "application/json", produces = "application/json", tags = {
        "Payment Tracking Lists" })
public class PaymentTrackingListsApi {

    @Autowired
    private PaymentTrackingListsBusinnes businnes;

    @Autowired
    private PaymentTrackingInitializerBusinnes initializerBusinnes;

    @GetMapping(value = "/locations")
    public ResponseEntity<?> getAheDeliveryLists() {
        return businnes.getLocationsDeliveryLists();
    }

    @GetMapping(value = "/kits")
    public ResponseEntity<?> getKitsDeliveryLists() {
        return businnes.getKitsDeliveryLists();
    }

    @GetMapping(value = "/support-validation/spgr-bpins")
    public ResponseEntity<?> getSupportValidationSpgrBpinOptions() {
        return businnes.getSupportValidationSpgrBpinOptions();
    }

    @GetMapping(value = "/initializer/{contratoId}")
    public ResponseEntity<?> getInitializationContext(@PathVariable("contratoId") String contratoId,
            HttpServletRequest request) {
                
        return initializerBusinnes.getInitializationContext(contratoId, request);
    }
}
