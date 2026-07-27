package co.com.interkont.wsmiobra.businnes;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import co.com.interkont.wsmiobra.config.Constantes;
import co.com.interkont.wsmiobra.config.JwtRequestClaimsReader;
import co.com.interkont.wsmiobra.config.PaymentTrackingInitializerContractTypeConfig;
import co.com.interkont.wsmiobra.models.ContractModification;
import co.com.interkont.wsmiobra.models.PaymentTrackingCatalogSmmlv;
import co.com.interkont.wsmiobra.models.ResponseGeneric;
import co.com.interkont.wsmiobra.repository.PaymentTrackingCatalogSmmlvRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingInitializerRepository;
import co.com.interkont.wsmiobra.repository.projection.PaymentTrackingInitializerContextView;
import co.com.interkont.wsmiobra.repository.projection.PaymentTrackingInitializerSupportAssignmentView;
import co.com.interkont.wsmiobra.service.ContractModificationService;

@Component
public class PaymentTrackingInitializerBusinnes {

    @Autowired
    private PaymentTrackingInitializerRepository initializerRepository;

    @Autowired
    private PaymentTrackingInitializerContractTypeConfig contractTypeConfig;

    @Autowired
    private PaymentTrackingReportBusinnes paymentTrackingReportBusinnes;

    @Autowired
    private PaymentTrackingCatalogSmmlvRepository smmlvRepository;

    @Autowired
    private ContractModificationService contractModificationService;

    @Autowired
    private JwtRequestClaimsReader jwtRequestClaimsReader;

    public ResponseEntity<?> getInitializationContext(String contratoId, HttpServletRequest request) {
        try {
            List<PaymentTrackingInitializerContextView> rows = initializerRepository
                    .findInitializationContextByContractId(contratoId);
            List<PaymentTrackingInitializerSupportAssignmentView> assignmentRows = initializerRepository
                    .findSupportAssignmentsByContractId(contratoId);

            if (rows == null || rows.isEmpty()) {
                ResponseGeneric notFoundResponse = new ResponseGeneric();
                notFoundResponse.setStatus(false);
                notFoundResponse.setStatusText("Error");
                notFoundResponse.setMessage("No se encontró contexto de inicialización para el contrato: " + contratoId);
                return new ResponseEntity<ResponseGeneric>(notFoundResponse, HttpStatus.NOT_FOUND);
            }

            PaymentTrackingInitializerContextView row = rows.get(0);
            Integer contractTypeId = row.getInttipocontrato();
            Integer personTypeRaw = row.getIntTipoPersonaJuridica();
            Integer thirdPartyId = row.getIntcodigo();
            Integer supervisorIdRaw = row.getIntidsupervisor();
            Double montoContrato = row.getNumvlrcontrato();
            Date fechaInicio = row.getDatefechaini();
            Date fechaFin = row.getDatefechafin();
            
            Map<String, Object> response = new LinkedHashMap<String, Object>();
            response.put("contratoId", contratoId);

            //PARCHE: si no hay tipofuente y linea, se trata como Orden de Proveeduría, deben ser 2 y 2 para cumplir con la regla del cliente
            // orden de proveeduria y asistencia humanitaria
            String contractTypeFallback = isOrdenProveeduriaByFuenteAndLinea(row)
                    ? Constantes.PAYMENT_TRACKING_CONTRACT_TYPE_ORDEN_PROVEEDURIA
                    : row.getStrdesctipocontrato();

            response.put("contractType", resolveContractType(contractTypeId, contractTypeFallback));
            response.put("personType", resolvePersonType(personTypeRaw));
            response.put("supervisorId", supervisorIdRaw);
            response.put("contractValue", montoContrato);
            response.put("dateStart", fechaInicio);
            response.put("dateEnd", fechaFin);
            //response.put("roleSupport", "Administrativo");
            response.put("supportAssignments", buildSupportAssignments(assignmentRows));
            response.put("smmlv", buildSmmlvObject());

            Map<String, Object> metadata = new LinkedHashMap<String, Object>();
            metadata.put("source", "db_view");
            //metadata.put("contractTypeId", contractTypeId);
            metadata.put("thirdPartyId", thirdPartyId);
            metadata.put("notes", "contractType y personType obtenidos desde vista de inicialización.");
            response.put("metadata", metadata);

            response.put("contractors", buildContractorsForInitializer(contratoId, request));

            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        } catch (Exception e) {
            ResponseGeneric response = new ResponseGeneric();
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    private List<Map<String, Object>> buildContractorsForInitializer(String contratoId, HttpServletRequest request) {
        Integer contractId = parseContractId(contratoId);
        if (contractId == null) {
            return new ArrayList<Map<String, Object>>();
        }
        Optional<Integer> terceroOpt = jwtRequestClaimsReader.readTerceroId(request);
        
        if (!terceroOpt.isPresent()) {
            return new ArrayList<Map<String, Object>>();
        }
        Optional<ContractModification> mod = contractModificationService
                .findLatestByContractIdAndAssigneeEntityId(contractId, terceroOpt.get());
        System.out.println(contractId);
        System.out.println(terceroOpt.get());
        if (!mod.isPresent()) {
            return new ArrayList<Map<String, Object>>();
        }
        ContractModification m = mod.get();
        Map<String, Object> item = new LinkedHashMap<String, Object>();
        item.put("identity", m.getAssigneeEntityId());
        item.put("name", m.getAssigneeEconomicName());
        item.put("date", m.getSelectedModificationDate() == null ? null : m.getSelectedModificationDate().toString());
        List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
        list.add(item);
        return list;
    }

    private Integer parseContractId(String contratoId) {
        if (contratoId == null || contratoId.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(contratoId.trim());
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private Map<String, Object> buildSmmlvObject() {
        List<PaymentTrackingCatalogSmmlv> rows = smmlvRepository.findAllByOrderByAnioAscIdAsc();
        List<Map<String, Object>> records = new java.util.ArrayList<Map<String, Object>>();
        for (PaymentTrackingCatalogSmmlv row : rows) {
            Map<String, Object> item = new LinkedHashMap<String, Object>();
            item.put("id", row.getId());
            item.put("anio", row.getAnio());
            item.put("monto", row.getMonto());
            records.add(item);
        }

        Map<String, Object> smmlv = new LinkedHashMap<String, Object>();
        smmlv.put("records", records);
        return smmlv;
    }

    private boolean isOrdenProveeduriaByFuenteAndLinea(PaymentTrackingInitializerContextView row) {
        if (row == null) {
            return false;
        }
        Integer marker = Constantes.PAYMENT_TRACKING_ORDEN_PROVEEDURIA_FUENTE_LINEA_ID;
        return marker.equals(row.getDateidtipofuentecontrato())
                && marker.equals(row.getDateidlineacontrato());
    }

    private String resolveContractType(Integer contractTypeId, String contractTypeDescription) {
        String mapped = null;
        if (contractTypeConfig != null && contractTypeConfig.getContractTypeById() != null) {
            mapped = contractTypeConfig.getContractTypeById().get(contractTypeId);
        }
        if (mapped != null && !mapped.trim().isEmpty()) {
            return mapped;
        }
        return contractTypeDescription == null ? "" : contractTypeDescription.trim();
    }

    private String resolvePersonType(Integer personTypeRaw) {
        if (personTypeRaw == null) {
            return "N";
        }
        if (Integer.valueOf(2).equals(personTypeRaw)) {
            return "J";
        }
        if (Integer.valueOf(1).equals(personTypeRaw)) {
            return "N";
        }
        return String.valueOf(personTypeRaw);
    }

    private List<Map<String, Object>> buildSupportAssignments(
            List<PaymentTrackingInitializerSupportAssignmentView> assignmentRows) {
        List<Map<String, Object>> assignments = new java.util.ArrayList<Map<String, Object>>();
        if (assignmentRows == null || assignmentRows.isEmpty()) {
            return assignments;
        }

        Set<String> dedupe = new LinkedHashSet<String>();
        for (PaymentTrackingInitializerSupportAssignmentView row : assignmentRows) {
            if (row == null) {
                continue;
            }
            Integer thirdPartyId = row.getThirdPartyId();
            Integer supportTypeId = row.getSupportTypeId();
            Integer userId = row.getUserId();

            String key = String.valueOf(thirdPartyId) + "|" + String.valueOf(supportTypeId) + "|" + String.valueOf(userId);
            if (!dedupe.add(key)) {
                continue;
            }

            Map<String, Object> item = new LinkedHashMap<String, Object>();
            item.put("thirdPartyId", thirdPartyId);
            item.put("supportRoleName", paymentTrackingReportBusinnes.supportRoleName(supportTypeId));
            item.put("userId", userId);
            assignments.add(item);
        }
        return assignments;
    }
}
