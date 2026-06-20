package co.com.interkont.wsmiobra.businnes;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import co.com.interkont.wsmiobra.models.PaymentTrackingCatalogDepartment;
import co.com.interkont.wsmiobra.models.PaymentTrackingCatalogItemKit;
import co.com.interkont.wsmiobra.models.PaymentTrackingCatalogMunicipality;
import co.com.interkont.wsmiobra.models.PaymentTrackingCatalogSpgrBpin;
import co.com.interkont.wsmiobra.models.ResponseGeneric;
import co.com.interkont.wsmiobra.repository.PaymentTrackingCatalogDepartmentRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingCatalogItemKitRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingCatalogMunicipalityRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingCatalogSpgrBpinRepository;

@Component
public class PaymentTrackingListsBusinnes {

    @Autowired
    private PaymentTrackingCatalogItemKitRepository itemKitRepo;

    @Autowired
    private PaymentTrackingCatalogDepartmentRepository departmentRepo;

    @Autowired
    private PaymentTrackingCatalogMunicipalityRepository municipalityRepo;

    @Autowired
    private PaymentTrackingCatalogSpgrBpinRepository spgrBpinRepo;

    public ResponseEntity<?> getLocationsDeliveryLists() {
        try {
            //List<PaymentTrackingCatalogItemKit> itemKits = itemKitRepo.findByActiveTrueOrderByDisplayOrderAscNameAsc();
            List<PaymentTrackingCatalogDepartment> departments = departmentRepo.findByActiveTrueOrderByDisplayOrderAscNameAsc();
            List<Integer> departmentIds = departments.stream().map(PaymentTrackingCatalogDepartment::getId).collect(Collectors.toList());
            List<PaymentTrackingCatalogMunicipality> municipalities = departmentIds.isEmpty()
                    ? new ArrayList<PaymentTrackingCatalogMunicipality>()
                    : municipalityRepo.findByDepartmentIdInAndActiveTrueOrderByDepartmentIdAscDisplayOrderAscNameAsc(departmentIds);

            Map<Integer, List<PaymentTrackingCatalogMunicipality>> municipalitiesByDepartment = municipalities.stream()
                    .collect(Collectors.groupingBy(PaymentTrackingCatalogMunicipality::getDepartmentId, LinkedHashMap::new, Collectors.toList()));

            /*List<Map<String, Object>> itemKitOptions = new ArrayList<Map<String, Object>>();
            for (PaymentTrackingCatalogItemKit item : itemKits) {
                Map<String, Object> row = new LinkedHashMap<String, Object>();
                row.put("label", item.getName());
                row.put("value", item.getName());
                itemKitOptions.add(row);
            }*/

            List<Map<String, Object>> departmentOptions = new ArrayList<Map<String, Object>>();
            for (PaymentTrackingCatalogDepartment department : departments) {
                Map<String, Object> row = new LinkedHashMap<String, Object>();
                row.put("label", department.getName());
                row.put("value", department.getName());

                List<Map<String, Object>> municipalityOptions = new ArrayList<Map<String, Object>>();
                List<PaymentTrackingCatalogMunicipality> municipalityRows = municipalitiesByDepartment
                        .getOrDefault(department.getId(), new ArrayList<PaymentTrackingCatalogMunicipality>());
                for (PaymentTrackingCatalogMunicipality municipality : municipalityRows) {
                    Map<String, Object> municipalityItem = new LinkedHashMap<String, Object>();
                    municipalityItem.put("label", municipality.getName());
                    municipalityItem.put("value", municipality.getName());
                    municipalityOptions.add(municipalityItem);
                }
                row.put("municipalities", municipalityOptions);
                departmentOptions.add(row);
            }

            Map<String, Object> response = new LinkedHashMap<String, Object>();
            response.put("departmentOptions", departmentOptions);
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        } catch (Exception e) {
            ResponseGeneric response = new ResponseGeneric();
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<?> getKitsDeliveryLists() {
        try {
            List<PaymentTrackingCatalogItemKit> itemKits = itemKitRepo.findByActiveTrueOrderByDisplayOrderAscNameAsc();
            List<Map<String, Object>> itemKitOptions = new ArrayList<Map<String, Object>>();
            for (PaymentTrackingCatalogItemKit item : itemKits) {
                Map<String, Object> row = new LinkedHashMap<String, Object>();
                row.put("label", item.getName());
                row.put("value", item.getName());
                itemKitOptions.add(row);
            }


            Map<String, Object> response = new LinkedHashMap<String, Object>();
            response.put("itemKitOptions", itemKitOptions);
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        } catch (Exception e) {
            ResponseGeneric response = new ResponseGeneric();
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

   
    public ResponseEntity<?> getSupportValidationSpgrBpinOptions() {
        try {
            List<PaymentTrackingCatalogSpgrBpin> rows = spgrBpinRepo.findByActiveTrueOrderByDisplayOrderAscCodeAsc();
            List<Map<String, Object>> options = new ArrayList<Map<String, Object>>();
            for (PaymentTrackingCatalogSpgrBpin row : rows) {
                Map<String, Object> item = new LinkedHashMap<String, Object>();
                item.put("code", row.getCode());
                item.put("description", row.getDescription());
                options.add(item);
            }

            Map<String, Object> response = new LinkedHashMap<String, Object>();
            response.put("spgrBpinOptions", options);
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
