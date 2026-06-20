package co.com.interkont.wsmiobra.businnes;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import co.com.interkont.wsmiobra.models.PaymentTrackingCatalogSupervisorCertification;
import co.com.interkont.wsmiobra.models.ResponseGeneric;
import co.com.interkont.wsmiobra.repository.PaymentTrackingCatalogSupervisorCertificationRepository;

@Component
public class PaymentTrackingSupervisorCertificationsListsBusinnes {

    @Autowired
    private PaymentTrackingCatalogSupervisorCertificationRepository catalogRepo;

    public ResponseEntity<?> getSupervisorCertificationCatalog() {
        try {
            List<PaymentTrackingCatalogSupervisorCertification> rows = catalogRepo
                    .findByActiveTrueOrderByDisplayOrderAscItemNumberAsc();
            List<Map<String, Object>> items = new ArrayList<Map<String, Object>>();
            for (PaymentTrackingCatalogSupervisorCertification row : rows) {
                Map<String, Object> item = new LinkedHashMap<String, Object>();
                item.put("catalogId", row.getId());
                item.put("itemNumber", row.getItemNumber());
                item.put("text", row.getCertificationText());
                item.put("appliesAllContracts", row.getAppliesAllContracts());
                item.put("requiresProfessionalServices", row.getRequiresProfessionalServices());
                item.put("paymentPhase", row.getPaymentPhase());
                item.put("displayOrder", row.getDisplayOrder());
                items.add(item);
            }
            Map<String, Object> response = new LinkedHashMap<String, Object>();
            response.put("certificationCatalog", items);
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        } catch (Exception e) {
            ResponseGeneric response = new ResponseGeneric();
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }
}
