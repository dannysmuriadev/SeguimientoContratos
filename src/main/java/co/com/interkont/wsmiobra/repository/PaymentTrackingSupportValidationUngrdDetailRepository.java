package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingSupportValidationUngrdDetail;

@Repository
public interface PaymentTrackingSupportValidationUngrdDetailRepository extends JpaRepository<PaymentTrackingSupportValidationUngrdDetail, Integer> {

    List<PaymentTrackingSupportValidationUngrdDetail> findByHeaderIdOrderByIdAsc(Integer headerId);

    void deleteByHeaderId(Integer headerId);
}
