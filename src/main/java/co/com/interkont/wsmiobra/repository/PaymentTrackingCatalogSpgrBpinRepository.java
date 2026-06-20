package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingCatalogSpgrBpin;

@Repository
public interface PaymentTrackingCatalogSpgrBpinRepository extends JpaRepository<PaymentTrackingCatalogSpgrBpin, Integer> {

    List<PaymentTrackingCatalogSpgrBpin> findByActiveTrueOrderByDisplayOrderAscCodeAsc();
}
