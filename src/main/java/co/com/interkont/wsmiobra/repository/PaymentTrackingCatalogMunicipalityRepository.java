package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingCatalogMunicipality;

@Repository
public interface PaymentTrackingCatalogMunicipalityRepository extends JpaRepository<PaymentTrackingCatalogMunicipality, Integer> {

    List<PaymentTrackingCatalogMunicipality> findByDepartmentIdInAndActiveTrueOrderByDepartmentIdAscDisplayOrderAscNameAsc(List<Integer> departmentIds);
}
