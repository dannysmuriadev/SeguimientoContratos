package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

@Repository
public interface PaymentTrackingReportRepository extends JpaRepository<PaymentTrackingReport, Integer> {

    List<PaymentTrackingReport> findByContratoIdOrderByIdDesc(String contratoId);

    @Query(value = "SELECT alarmas.f_alarma_32(?1)", nativeQuery = true)
    Boolean executeAlarm32(Integer contratoId);

    @Query(value = "SELECT alarmas.f_alarma_33(?1)", nativeQuery = true)
    Boolean executeAlarm33(Integer contratoId);

    @Query(value = "SELECT alarmas.f_alarma_34(?1)", nativeQuery = true)
    Boolean executeAlarm34(Integer contratoId);
}
