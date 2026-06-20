package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingSupplementarySupport;

@Repository
public interface PaymentTrackingSupplementarySupportRepository extends JpaRepository<PaymentTrackingSupplementarySupport, Integer> {

    List<PaymentTrackingSupplementarySupport> findBySupplementaryIdOrderByIdAsc(Integer supplementaryId);

    void deleteBySupplementaryId(Integer supplementaryId);
}
