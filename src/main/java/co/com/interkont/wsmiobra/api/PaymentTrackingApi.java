package co.com.interkont.wsmiobra.api;

import java.util.Map;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import co.com.interkont.wsmiobra.businnes.PaymentTrackingReportBusinnes;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingAheExecutionRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingContractorSignatureRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingContractorSupportDocsRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingPilaRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingReportExecutionCodesRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingRetentionRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingSupplementaryRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingSupervisorCertificationFormDataRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingSupervisorCertificationRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingSupportValidationRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingTrackingRequestDto;
import io.swagger.annotations.ApiOperation;

@RestController
@RequestMapping(value = "/api/v1/payment-tracking")
public class PaymentTrackingApi {

    @Autowired
    PaymentTrackingReportBusinnes businnes;

    @GetMapping(value = "/reports")
    public ResponseEntity<?> listReports(@RequestParam(value = "contratoId", required = false) String contratoId) {
        return businnes.listReports(contratoId);
    }

    @GetMapping(value = "/reports/by-contract/{contratoId}")
    public ResponseEntity<?> listReportsByContract(@PathVariable("contratoId") String contratoId) {
        return businnes.listReportsByContract(contratoId);
    }

    @GetMapping(value = "/reports/{id}")
    public ResponseEntity<?> getReport(@PathVariable("id") Integer id) {
        return businnes.getReportById(id);
    }

    @PostMapping(value = "/reports")
    public ResponseEntity<?> createReport(@RequestBody(required = true) Map<String, Object> payload) {
        return businnes.createReport(payload);
    }

    @PutMapping(value = "/reports/{id}")
    public ResponseEntity<?> updateReport(@PathVariable("id") Integer id,
            @RequestBody(required = true) Map<String, Object> payload) {
        return businnes.updateReport(id, payload);
    }

    @ApiOperation(value = "Actualizar códigos de ejecución y firma",
            notes = "Todos los campos son opcionales: exeCode, signatureCode, respuestaAutorizacionFirma "
                    + "y respuestaEjecucionFirma (JSON, máx. 1000 caracteres). Solo se actualizan los campos "
                    + "presentes en el body; los demás conservan su valor. Body vacío no genera error.")
    @PutMapping(value = "/reports/{reportId}/execution-codes")
    public ResponseEntity<?> updateExecutionCodes(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = false) PaymentTrackingReportExecutionCodesRequestDto payload) {
        return businnes.updateExecutionCodes(reportId, payload);
    }

    @DeleteMapping(value = "/reports/{id}")
    public ResponseEntity<?> deleteReport(@PathVariable("id") Integer id) {
        return businnes.deleteReport(id);
    }
    
    @GetMapping(value = "/reports/{reportId}/tracking")
    public ResponseEntity<?> getTracking(@PathVariable("reportId") Integer reportId) {
        return businnes.getTracking(reportId);
    }
    
    @PostMapping(value = "/reports/{reportId}/tracking")
    public ResponseEntity<?> createTracking(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingTrackingRequestDto payload) {
        return businnes.saveOrUpdateTracking(reportId, payload);
    }
    
    @PutMapping(value = "/reports/{reportId}/tracking")
    public ResponseEntity<?> updateTracking(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingTrackingRequestDto payload) {
        return businnes.saveOrUpdateTracking(reportId, payload);
    }
    
    @GetMapping(value = "/reports/{reportId}/retention")
    public ResponseEntity<?> getRetention(@PathVariable("reportId") Integer reportId) {
        return businnes.getRetention(reportId);
    }
    
    @PostMapping(value = "/reports/{reportId}/retention")
    public ResponseEntity<?> createRetention(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingRetentionRequestDto payload) {
        return businnes.saveOrUpdateRetention(reportId, payload);
    }
    
    @PutMapping(value = "/reports/{reportId}/retention")
    public ResponseEntity<?> updateRetention(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingRetentionRequestDto payload) {
        return businnes.saveOrUpdateRetention(reportId, payload);
    }

    @GetMapping(value = "/reports/{reportId}/ahe-execution")
    public ResponseEntity<?> getAheExecution(@PathVariable("reportId") Integer reportId) {
        return businnes.getAheExecution(reportId);
    }
    
    @PostMapping(value = "/reports/{reportId}/ahe-execution")
    public ResponseEntity<?> createAheExecution(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingAheExecutionRequestDto payload) {
        return businnes.saveOrUpdateAheExecution(reportId, payload);
    }
    
    @PutMapping(value = "/reports/{reportId}/ahe-execution")
    public ResponseEntity<?> updateAheExecution(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingAheExecutionRequestDto payload) {
        return businnes.saveOrUpdateAheExecution(reportId, payload);
    }

    @GetMapping(value = "/reports/{reportId}/pila")
    public ResponseEntity<?> getPila(@PathVariable("reportId") Integer reportId) {
        return businnes.getPila(reportId);
    }
    
    @PostMapping(value = "/reports/{reportId}/pila")
    public ResponseEntity<?> createPila(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingPilaRequestDto payload) {
        return businnes.saveOrUpdatePila(reportId, payload);
    }
    
    @PutMapping(value = "/reports/{reportId}/pila")
    public ResponseEntity<?> updatePila(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingPilaRequestDto payload) {
        return businnes.saveOrUpdatePila(reportId, payload);
    }

    @GetMapping(value = "/reports/{reportId}/supplementary")
    public ResponseEntity<?> getSupplementary(@PathVariable("reportId") Integer reportId) {
        return businnes.getSupplementary(reportId);
    }
    
    @PostMapping(value = "/reports/{reportId}/supplementary")
    public ResponseEntity<?> createSupplementary(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingSupplementaryRequestDto payload) {
        return businnes.saveOrUpdateSupplementary(reportId, payload);
    }
    
    @PutMapping(value = "/reports/{reportId}/supplementary")
    public ResponseEntity<?> updateSupplementary(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingSupplementaryRequestDto payload) {
        return businnes.saveOrUpdateSupplementary(reportId, payload);
    }

    @GetMapping(value = "/reports/{reportId}/contractor-signature")
    public ResponseEntity<?> getContractorSignature(@PathVariable("reportId") Integer reportId) {
        return businnes.getContractorSignature(reportId);
    }
    
    @PostMapping(value = "/reports/{reportId}/contractor-signature")
    public ResponseEntity<?> createContractorSignature(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingContractorSignatureRequestDto payload) {
        return businnes.saveOrUpdateContractorSignature(reportId, payload);
    }
    
    @PutMapping(value = "/reports/{reportId}/contractor-signature")
    public ResponseEntity<?> updateContractorSignature(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingContractorSignatureRequestDto payload) {
        return businnes.saveOrUpdateContractorSignature(reportId, payload);
    }

    @PutMapping(value = "/reports/{reportId}/contractor-signature/support-documents")
    public ResponseEntity<?> saveContractorSupportDocuments(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingContractorSupportDocsRequestDto payload) {
        return businnes.saveOrUpdateContractorSupportDocuments(reportId, payload);
    }

    @GetMapping(value = "/reports/{reportId}/support-validation")
    public ResponseEntity<?> getSupportValidation(@PathVariable("reportId") Integer reportId) {
        return businnes.getSupportValidation(reportId);
    }

    @PostMapping(value = "/reports/{reportId}/support-validation")
    public ResponseEntity<?> createSupportValidation(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingSupportValidationRequestDto payload) {
        return businnes.saveOrUpdateSupportValidation(reportId, payload);
    }

    @PutMapping(value = "/reports/{reportId}/support-validation")
    public ResponseEntity<?> updateSupportValidation(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingSupportValidationRequestDto payload) {
        return businnes.saveOrUpdateSupportValidation(reportId, payload);
    }

    @GetMapping(value = "/reports/{reportId}/supervisor-certification")
    public ResponseEntity<?> getSupervisorCertification(@PathVariable("reportId") Integer reportId) {
        return businnes.getSupervisorCertification(reportId);
    }
    
    @PostMapping(value = "/reports/{reportId}/supervisor-certification")
    public ResponseEntity<?> createSupervisorCertification(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingSupervisorCertificationRequestDto payload) {
        return businnes.saveOrUpdateSupervisorCertification(reportId, payload);
    }
    
    @PutMapping(value = "/reports/{reportId}/supervisor-certification")
    public ResponseEntity<?> updateSupervisorCertification(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingSupervisorCertificationRequestDto payload) {
        return businnes.saveOrUpdateSupervisorCertification(reportId, payload);
    }

    @PutMapping(value = "/reports/{reportId}/supervisor-certification/form-data")
    public ResponseEntity<?> saveSupervisorCertificationFormData(@PathVariable("reportId") Integer reportId,
            @Valid @RequestBody(required = true) PaymentTrackingSupervisorCertificationFormDataRequestDto payload) {
        return businnes.saveOrUpdateSupervisorCertificationFormData(reportId, payload);
    }
    
    @GetMapping(value = "/contracts/{contratoId}/obligations")
    public ResponseEntity<?> getContractObligations(@PathVariable("contratoId") String contratoId) {
        return businnes.getContractObligations(contratoId);
    }
    
    @PostMapping(value = "/contracts/{contratoId}/obligations")
    public ResponseEntity<?> createContractObligation(@PathVariable("contratoId") String contratoId,
            @RequestBody(required = true) Map<String, Object> payload) {
        return businnes.createContractObligation(contratoId, payload);
    }

    @PutMapping(value = "/contracts/{contratoId}/obligations/{obligationId}")
    public ResponseEntity<?> updateContractObligation(@PathVariable("contratoId") String contratoId,
            @PathVariable("obligationId") Integer obligationId,
            @RequestBody(required = true) Map<String, Object> payload) {
        return businnes.updateContractObligation(contratoId, obligationId, payload);
    }

    @DeleteMapping(value = "/contracts/{contratoId}/obligations/{obligationId}")
    public ResponseEntity<?> deleteContractObligation(@PathVariable("contratoId") String contratoId,
            @PathVariable("obligationId") Integer obligationId) {
        return businnes.deleteContractObligation(contratoId, obligationId);
    }
    
    @GetMapping(value = "/contracts/{contratoId}/reports")
    public ResponseEntity<?> getContractReports(@PathVariable("contratoId") String contratoId) {
        return businnes.getContractReports(contratoId);
    }

    @GetMapping(value = "/contracts/{contratoId}/execution-locations")
    public ResponseEntity<?> getContractExecutionLocations(@PathVariable("contratoId") String contratoId) {
        return businnes.getContractExecutionLocations(contratoId);
    }

    @PostMapping(value = "/reports/{reportId}/contractor-signature/documents", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadContractorDocument(@PathVariable("reportId") Integer reportId,
            @RequestParam("file") MultipartFile file,
            @RequestParam("nombreArchivo") String nombreArchivo,
            @RequestParam("tipoDocumento") String tipoDocumento) {
        return businnes.uploadContractorDocument(reportId, file, nombreArchivo, tipoDocumento);
    }

    @DeleteMapping(value = "/reports/{reportId}/contractor-signature/documents/{id}")
    public ResponseEntity<?> deleteContractorDocument(@PathVariable("reportId") Integer reportId,
            @PathVariable("id") Integer id) {
        return businnes.deleteContractorDocument(reportId, id);
    }

    @GetMapping(value = "/reports/{reportId}/contractor-signature/generate-pdf")
    public ResponseEntity<?> generateContractorPdf(@PathVariable("reportId") Integer reportId) {
        return businnes.generateContractorPdf(reportId);
    }

    @GetMapping(value = "/reports/{reportId}/contractor-signature/uniquecode")
    public ResponseEntity<?> generateContractorUniquecode(@PathVariable("reportId") Integer reportId) {
        return businnes.generateContractorReportUniquecode(reportId);
    }

    @PostMapping(value = "/reports/{reportId}/supervisor-certification/document", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadSupervisorDocument(@PathVariable("reportId") Integer reportId,
            @RequestParam("file") MultipartFile file,
            @RequestParam("nombreArchivo") String nombreArchivo) {
        return businnes.uploadSupervisorDocument(reportId, file, nombreArchivo);
    }

    @DeleteMapping(value = "/reports/{reportId}/supervisor-certification/document")
    public ResponseEntity<?> deleteSupervisorDocument(@PathVariable("reportId") Integer reportId) {
        return businnes.deleteSupervisorDocument(reportId);
    }

    /**
     * Descarga el PDF de supervisión desde BIRT en el servidor. Respuesta: reportId, code, uniquecode,
     * bytesLength, contentSha256, fetchedAt, birtPdfUrl, mockSigningPortalUrl (demo).
     */
    @PostMapping(value = "/reports/{reportId}/supervisor-certification/birt-pdf")
    public ResponseEntity<?> fetchSupervisorBirtPdf(@PathVariable("reportId") Integer reportId) {
        return businnes.fetchSupervisorReportPdfFromBirt(reportId);
    }
}
