package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingAheDelivery;

@Repository
public interface PaymentTrackingAheDeliveryRepository extends JpaRepository<PaymentTrackingAheDelivery, Integer> {

    List<PaymentTrackingAheDelivery> findByAheExecutionIdOrderByIdAsc(Integer aheExecutionId);

    void deleteByAheExecutionId(Integer aheExecutionId);
}
