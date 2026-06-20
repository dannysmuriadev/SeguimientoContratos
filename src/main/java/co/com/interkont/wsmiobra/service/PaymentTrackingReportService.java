package co.com.interkont.wsmiobra.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;
import co.com.interkont.wsmiobra.repository.PaymentTrackingReportRepository;

@Service
public class PaymentTrackingReportService {

    @Autowired
    PaymentTrackingReportRepository repo;

    public PaymentTrackingReport save(PaymentTrackingReport entity) {
        return repo.save(entity);
    }

    public Optional<PaymentTrackingReport> findById(Integer id) {
        return repo.findById(id);
    }

    public List<PaymentTrackingReport> findAll() {
        return repo.findAll();
    }

    public List<PaymentTrackingReport> findByContratoId(String contratoId) {
        return repo.findByContratoIdOrderByIdDesc(contratoId);
    }

    public void deleteById(Integer id) {
        repo.deleteById(id);
    }

    public Boolean executeAlarm32(Integer contratoId) {
        return repo.executeAlarm32(contratoId);
    }

    public Boolean executeAlarm33(Integer contratoId) {
        return repo.executeAlarm33(contratoId);
    }

    public Boolean executeAlarm34(Integer contratoId) {
        return repo.executeAlarm34(contratoId);
    }
}
