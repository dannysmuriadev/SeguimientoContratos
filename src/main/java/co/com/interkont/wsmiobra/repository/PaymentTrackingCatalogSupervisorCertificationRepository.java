package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingCatalogSupervisorCertification;

@Repository
public interface PaymentTrackingCatalogSupervisorCertificationRepository
        extends JpaRepository<PaymentTrackingCatalogSupervisorCertification, Integer> {

    List<PaymentTrackingCatalogSupervisorCertification> findByActiveTrueOrderByDisplayOrderAscItemNumberAsc();
}
