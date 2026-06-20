package co.com.interkont.wsmiobra.service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.interkont.wsmiobra.models.ContractModification;
import co.com.interkont.wsmiobra.repository.ContractModificationRepository;

@Service
public class ContractModificationService {

    @Autowired
    private ContractModificationRepository contractModificationRepository;

    public Optional<ContractModification> findById(Integer id) {
        if (id == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(contractModificationRepository.findNativeById(id));
    }

    public List<ContractModification> findByContractId(Integer contractId) {
        if (contractId == null) {
            return Collections.emptyList();
        }
        return contractModificationRepository.findAllNativeByContractId(contractId);
    }

    public Optional<ContractModification> findLatestByContractIdAndAssigneeEntityId(Integer contractId,
            Integer assigneeEntityId) {
        if (contractId == null || assigneeEntityId == null) {
            return Optional.empty();
        }
        List<ContractModification> rows = contractModificationRepository
                .findLatestNativeByContractIdAndAssigneeEntityId(contractId, assigneeEntityId);
        if (rows == null || rows.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(rows.get(0));
    }
}
