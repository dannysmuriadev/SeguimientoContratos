package co.com.interkont.wsmiobra.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingStepRetention;

@Repository
public interface PaymentTrackingStepRetentionRepository extends JpaRepository<PaymentTrackingStepRetention, Integer> {

    Optional<PaymentTrackingStepRetention> findByReportId(Integer reportId);
}
