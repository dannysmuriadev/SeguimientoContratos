package co.com.interkont.wsmiobra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReportAudit;

@Repository
public interface PaymentTrackingReportAuditRepository extends JpaRepository<PaymentTrackingReportAudit, Integer> {
}
