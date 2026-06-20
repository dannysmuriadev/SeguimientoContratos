package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingSupervisorCertificationItem;

@Repository
public interface PaymentTrackingSupervisorCertificationItemRepository
        extends JpaRepository<PaymentTrackingSupervisorCertificationItem, Integer> {

    List<PaymentTrackingSupervisorCertificationItem> findByReportIdOrderByCatalogIdAsc(Integer reportId);

    void deleteByReportId(Integer reportId);
}
