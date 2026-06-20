package co.com.interkont.wsmiobra.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingSupportValidationApproval;
import co.com.interkont.wsmiobra.repository.projection.SupportValidationAssignmentView;

@Repository
public interface PaymentTrackingSupportValidationApprovalRepository extends JpaRepository<PaymentTrackingSupportValidationApproval, Integer> {

    List<PaymentTrackingSupportValidationApproval> findByReportIdOrderBySupportTypeIdAscThirdPartyIdAsc(Integer reportId);

    Optional<PaymentTrackingSupportValidationApproval> findByReportIdAndSupportTypeIdAndThirdPartyId(Integer reportId, Integer supportTypeId, Integer thirdPartyId);

    long countByReportId(Integer reportId);

    @Query(value = "SELECT t.intcodigo AS thirdPartyId, "
            + "t.strnombrecompleto AS fullName, "
            + "fsc.id_tipo_apoyo AS supportTypeId, "
            + "CAST(fsc.contrato_id AS varchar) AS contractId "
            + "FROM autenticacion.tercero t "
            + "JOIN public.form_supervisor_contrato fsc ON t.intcodigo = fsc.supervisor_id "
            + "WHERE CAST(fsc.contrato_id AS varchar) = ?1", nativeQuery = true)
    List<SupportValidationAssignmentView> findAssignmentsByContractId(String contractId);
}
