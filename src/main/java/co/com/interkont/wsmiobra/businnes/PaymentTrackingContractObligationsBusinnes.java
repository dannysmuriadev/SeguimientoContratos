package co.com.interkont.wsmiobra.businnes;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import co.com.interkont.wsmiobra.config.SecurityUserContext;
import co.com.interkont.wsmiobra.models.PaymentTrackingContractObligation;
import co.com.interkont.wsmiobra.models.PaymentTrackingObligation;
import co.com.interkont.wsmiobra.models.PaymentTrackingReport;
import co.com.interkont.wsmiobra.models.ResponseGeneric;
import co.com.interkont.wsmiobra.repository.PaymentTrackingContractObligationRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingObligationRepository;
import co.com.interkont.wsmiobra.service.PaymentTrackingReportService;

@Component
public class PaymentTrackingContractObligationsBusinnes {

    @Autowired
    private PaymentTrackingContractObligationRepository contractObligationRepo;

    @Autowired
    private PaymentTrackingObligationRepository obligationRepo;

    @Autowired
    private PaymentTrackingReportService reportService;

    public ResponseEntity<?> getContractObligations(String contratoId) {
        List<PaymentTrackingContractObligation> obligations = contractObligationRepo.findByContratoIdOrderByIdAsc(contratoId);
        List<PaymentTrackingReport> reports = reportService.findByContratoId(contratoId);
        Set<String> usedDescriptions = new HashSet<String>();
        Map<String, Integer> maxPercentageByDescription = new LinkedHashMap<String, Integer>();
        Map<String, Boolean> completedByDescription = new LinkedHashMap<String, Boolean>();
        if (!reports.isEmpty()) {
            List<Integer> reportIds = new ArrayList<Integer>();
            for (PaymentTrackingReport report : reports) {
                if (report.getId() != null) {
                    reportIds.add(report.getId());
                }
            }
            if (!reportIds.isEmpty()) {
                List<PaymentTrackingObligation> reportObligations = obligationRepo.findByReportIdIn(reportIds);
                for (PaymentTrackingObligation obligation : reportObligations) {
                    String key = normalizeText(obligation.getDescripcion());
                    usedDescriptions.add(key);
                    int pct = obligation.getPorcentaje() != null ? obligation.getPorcentaje().intValue() : 0;
                    if (Boolean.TRUE.equals(obligation.getCompletado())) {
                        completedByDescription.put(key, Boolean.TRUE);
                        pct = 100;
                    }
                    Integer currentMax = maxPercentageByDescription.get(key);
                    if (currentMax == null || pct > currentMax.intValue()) {
                        maxPercentageByDescription.put(key, Integer.valueOf(pct));
                    }
                    if (pct >= 100) {
                        completedByDescription.put(key, Boolean.TRUE);
                    }
                }
            }
        }

        List<Map<String, Object>> out = new ArrayList<Map<String, Object>>();
        for (PaymentTrackingContractObligation obligation : obligations) {
            String normalizedDescription = normalizeText(obligation.getDescripcion());
            Integer reportedPercentage = maxPercentageByDescription.get(normalizedDescription);
            if (reportedPercentage == null) {
                reportedPercentage = Integer.valueOf(0);
            }
            Boolean reportedCompleted = completedByDescription.get(normalizedDescription);
            if (reportedCompleted == null) {
                reportedCompleted = Boolean.valueOf(reportedPercentage.intValue() >= 100);
            }
            Map<String, Object> item = new LinkedHashMap<String, Object>();
            item.put("id", obligation.getId());
            item.put("contractId", obligation.getContratoId());
            item.put("code", obligation.getCodigo());
            item.put("description", obligation.getDescripcion());
            item.put("hasAssociatedReports", usedDescriptions.contains(normalizedDescription));
            item.put("reportedPercentage", reportedPercentage);
            item.put("reportedCompleted", reportedCompleted);
            item.put("createdAt", obligation.getFechaCreacion());
            item.put("createdBy", obligation.getUsuarioCreacion());
            out.add(item);
        }
        return new ResponseEntity<List<Map<String, Object>>>(out, HttpStatus.OK);
    }

    public ResponseEntity<?> createContractObligation(String contratoId, Map<String, Object> payload) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            String descripcion = readString(payload, "description");
            if (descripcion == null || descripcion.trim().isEmpty()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("La descripción de la obligación es requerida.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
            }
            String code = readString(payload, "code");
            if (code == null || code.trim().isEmpty()) {
                Integer consecutivo = Integer.valueOf(1);
                Optional<PaymentTrackingContractObligation> last = contractObligationRepo.findTopByContratoIdOrderByIdDesc(contratoId);
                if (last.isPresent() && last.get().getId() != null) {
                    consecutivo = Integer.valueOf(last.get().getId().intValue() + 1);
                }
                code = "OBL-" + contratoId + "-" + consecutivo;
            }
            PaymentTrackingContractObligation entity = new PaymentTrackingContractObligation();
            entity.setContratoId(contratoId);
            entity.setCodigo(code);
            entity.setDescripcion(descripcion);
            entity.setUsuarioCreacion(SecurityUserContext.getCurrentUsernameOrSystem());
            entity.setFechaCreacion(LocalDateTime.now());
            contractObligationRepo.save(entity);
            return getContractObligations(contratoId);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<?> updateContractObligation(String contratoId, Integer obligationId, Map<String, Object> payload) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            Optional<PaymentTrackingContractObligation> find = contractObligationRepo.findByIdAndContratoId(obligationId, contratoId);
            if (!find.isPresent()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("No se encontró la obligación para el contrato.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
            }
            PaymentTrackingContractObligation current = find.get();

            String currentDescription = current.getDescripcion();
            if (hasAssociatedReportsForContractObligation(contratoId, currentDescription)) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("La obligación no se puede editar porque ya tiene informes asociados.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
            }

            String descripcion = readString(payload, "description");
            if (descripcion == null || descripcion.trim().isEmpty()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("La descripción de la obligación es requerida.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
            }

            String code = readString(payload, "code");
            if (code == null || code.trim().isEmpty()) {
                code = current.getCodigo();
            }

            current.setCodigo(code);
            current.setDescripcion(descripcion);
            contractObligationRepo.save(current);
            return getContractObligations(contratoId);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<?> deleteContractObligation(String contratoId, Integer obligationId) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            Optional<PaymentTrackingContractObligation> find = contractObligationRepo.findByIdAndContratoId(obligationId, contratoId);
            if (!find.isPresent()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("No se encontró la obligación para el contrato.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
            }
            PaymentTrackingContractObligation current = find.get();

            String currentDescription = current.getDescripcion();
            if (hasAssociatedReportsForContractObligation(contratoId, currentDescription)) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("La obligación no se puede eliminar porque ya tiene informes asociados.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
            }

            contractObligationRepo.delete(current);
            return getContractObligations(contratoId);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<?> getContractReports(String contratoId) {
        List<PaymentTrackingReport> list = reportService.findByContratoId(contratoId);
        return new ResponseEntity<List<PaymentTrackingReport>>(list, HttpStatus.OK);
    }

    private boolean hasAssociatedReportsForContractObligation(String contratoId, String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            return false;
        }
        List<PaymentTrackingReport> reports = reportService.findByContratoId(contratoId);
        if (reports.isEmpty()) {
            return false;
        }
        List<Integer> reportIds = new ArrayList<Integer>();
        for (PaymentTrackingReport report : reports) {
            if (report.getId() != null) {
                reportIds.add(report.getId());
            }
        }
        if (reportIds.isEmpty()) {
            return false;
        }
        String target = normalizeText(descripcion);
        List<PaymentTrackingObligation> obligations = obligationRepo.findByReportIdIn(reportIds);
        for (PaymentTrackingObligation obligation : obligations) {
            if (target.equals(normalizeText(obligation.getDescripcion()))) {
                return true;
            }
        }
        return false;
    }

    private String normalizeText(String text) {
        return text == null ? "" : text.trim().toLowerCase();
    }

    private String readString(Map<String, Object> payload, String key) {
        Object value = payload.get(key);
        return value == null ? null : String.valueOf(value);
    }
}
