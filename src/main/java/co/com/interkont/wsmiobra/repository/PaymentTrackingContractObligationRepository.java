package co.com.interkont.wsmiobra.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingContractObligation;

@Repository
public interface PaymentTrackingContractObligationRepository extends JpaRepository<PaymentTrackingContractObligation, Integer> {

    List<PaymentTrackingContractObligation> findByContratoIdOrderByIdAsc(String contratoId);

    Optional<PaymentTrackingContractObligation> findByIdAndContratoId(Integer id, String contratoId);

    Optional<PaymentTrackingContractObligation> findTopByContratoIdOrderByIdDesc(String contratoId);
}
