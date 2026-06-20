package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingCatalogItemKit;

@Repository
public interface PaymentTrackingCatalogItemKitRepository extends JpaRepository<PaymentTrackingCatalogItemKit, Integer> {

    List<PaymentTrackingCatalogItemKit> findByActiveTrueOrderByDisplayOrderAscNameAsc();
}
