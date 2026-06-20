package co.com.interkont.wsmiobra.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingStepSupplementary;

@Repository
public interface PaymentTrackingStepSupplementaryRepository extends JpaRepository<PaymentTrackingStepSupplementary, Integer> {

    Optional<PaymentTrackingStepSupplementary> findByReportId(Integer reportId);
}
