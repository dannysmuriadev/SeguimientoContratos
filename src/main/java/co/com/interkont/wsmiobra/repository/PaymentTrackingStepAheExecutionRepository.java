package co.com.interkont.wsmiobra.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingStepAheExecution;

@Repository
public interface PaymentTrackingStepAheExecutionRepository extends JpaRepository<PaymentTrackingStepAheExecution, Integer> {

    Optional<PaymentTrackingStepAheExecution> findByReportId(Integer reportId);
}
