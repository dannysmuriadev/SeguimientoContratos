package co.com.interkont.wsmiobra.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingSupportValidationAdminHeader;

@Repository
public interface PaymentTrackingSupportValidationAdminHeaderRepository extends JpaRepository<PaymentTrackingSupportValidationAdminHeader, Integer> {

    Optional<PaymentTrackingSupportValidationAdminHeader> findByReportId(Integer reportId);
}
