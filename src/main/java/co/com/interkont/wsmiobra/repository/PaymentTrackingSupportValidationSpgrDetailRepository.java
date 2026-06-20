package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingSupportValidationSpgrDetail;

@Repository
public interface PaymentTrackingSupportValidationSpgrDetailRepository extends JpaRepository<PaymentTrackingSupportValidationSpgrDetail, Integer> {

    List<PaymentTrackingSupportValidationSpgrDetail> findByHeaderIdOrderByIdAsc(Integer headerId);

    void deleteByHeaderId(Integer headerId);
}
