package co.com.interkont.wsmiobra.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingStepPila;

@Repository
public interface PaymentTrackingStepPilaRepository extends JpaRepository<PaymentTrackingStepPila, Integer> {

    Optional<PaymentTrackingStepPila> findByReportId(Integer reportId);
}
