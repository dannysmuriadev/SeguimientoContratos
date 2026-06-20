package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingCatalogSmmlv;

@Repository
public interface PaymentTrackingCatalogSmmlvRepository extends JpaRepository<PaymentTrackingCatalogSmmlv, Integer> {

    List<PaymentTrackingCatalogSmmlv> findAllByOrderByAnioAscIdAsc();
}
