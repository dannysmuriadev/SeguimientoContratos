package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingCatalogDepartment;

@Repository
public interface PaymentTrackingCatalogDepartmentRepository extends JpaRepository<PaymentTrackingCatalogDepartment, Integer> {

    List<PaymentTrackingCatalogDepartment> findByActiveTrueOrderByDisplayOrderAscNameAsc();
}
