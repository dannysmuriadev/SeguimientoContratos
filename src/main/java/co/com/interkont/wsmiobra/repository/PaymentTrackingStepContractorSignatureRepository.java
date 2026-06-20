package co.com.interkont.wsmiobra.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingStepContractorSignature;

@Repository
public interface PaymentTrackingStepContractorSignatureRepository extends JpaRepository<PaymentTrackingStepContractorSignature, Integer> {

    Optional<PaymentTrackingStepContractorSignature> findByReportId(Integer reportId);
}
