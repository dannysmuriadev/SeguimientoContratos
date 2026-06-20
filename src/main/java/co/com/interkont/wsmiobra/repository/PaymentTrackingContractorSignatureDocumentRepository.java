package co.com.interkont.wsmiobra.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingContractorSignatureDocument;

@Repository
public interface PaymentTrackingContractorSignatureDocumentRepository extends JpaRepository<PaymentTrackingContractorSignatureDocument, Integer> {

    Optional<PaymentTrackingContractorSignatureDocument> findByIdAndReportId(Integer id, Integer reportId);

    List<PaymentTrackingContractorSignatureDocument> findByReportIdOrderByIdAsc(Integer reportId);

    List<PaymentTrackingContractorSignatureDocument> findByReportIdAndTipoDocumentoOrderByIdAsc(Integer reportId, String tipoDocumento);

    void deleteByReportIdAndTipoDocumento(Integer reportId, String tipoDocumento);
}
