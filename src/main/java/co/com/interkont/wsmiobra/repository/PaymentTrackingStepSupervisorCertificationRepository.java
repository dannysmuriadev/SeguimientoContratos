package co.com.interkont.wsmiobra.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingStepSupervisorCertification;

@Repository
public interface PaymentTrackingStepSupervisorCertificationRepository extends JpaRepository<PaymentTrackingStepSupervisorCertification, Integer> {

    Optional<PaymentTrackingStepSupervisorCertification> findByReportId(Integer reportId);
}
