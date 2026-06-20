package co.com.interkont.wsmiobra.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import co.com.interkont.wsmiobra.models.PaymentTrackingExecutionLocation;

@Repository
public interface PaymentTrackingExecutionLocationRepository extends JpaRepository<PaymentTrackingExecutionLocation, Integer> {
    
    List<PaymentTrackingExecutionLocation> findByTrackingIdOrderByIdAsc(Integer trackingId);

    @Query(value = "SELECT * FROM seguimientos.payment_tracking_execution_locations "
            + "WHERE contrato_id = :contratoId "
            + "AND tracking_id = (SELECT MAX(tracking_id) FROM seguimientos.payment_tracking_execution_locations WHERE contrato_id = :contratoId) "
            + "ORDER BY id ASC", nativeQuery = true)
    List<PaymentTrackingExecutionLocation> findLatestByContratoId(@Param("contratoId") String contratoId);
    
    void deleteByTrackingId(Integer trackingId);
}
