package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingSupportValidationAdminDetail;

@Repository
public interface PaymentTrackingSupportValidationAdminDetailRepository extends JpaRepository<PaymentTrackingSupportValidationAdminDetail, Integer> {

    List<PaymentTrackingSupportValidationAdminDetail> findByReportIdOrderByIdAsc(Integer reportId);

    void deleteByReportId(Integer reportId);
}
