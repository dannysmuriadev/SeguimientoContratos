package co.com.interkont.wsmiobra.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingStepTracking;

@Repository
public interface PaymentTrackingStepTrackingRepository extends JpaRepository<PaymentTrackingStepTracking, Integer> {

    Optional<PaymentTrackingStepTracking> findByReportId(Integer reportId);
}
