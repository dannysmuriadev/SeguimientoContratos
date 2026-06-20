package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.ContractModification;

/**
 * Native PostgreSQL read queries on {@code public.modificacioncontrato}.
 */
@Repository
public interface ContractModificationRepository extends JpaRepository<ContractModification, Integer> {

    @Query(value = "SELECT * FROM public.modificacioncontrato WHERE oidmodificacion = :id", nativeQuery = true)
    ContractModification findNativeById(@Param("id") Integer id);

    @Query(value = "SELECT * FROM public.modificacioncontrato WHERE intidcontrato = :contractId "
            + "ORDER BY datefechamodificacionseleccionada DESC NULLS LAST, oidmodificacion DESC", nativeQuery = true)
    List<ContractModification> findAllNativeByContractId(@Param("contractId") Integer contractId);

    @Query(value = "SELECT * FROM public.modificacioncontrato WHERE intidcontrato = :contractId "
            + "AND intentidadcesionario = :assigneeEntityId "
            + "ORDER BY datefechamodificacionseleccionada DESC NULLS LAST, oidmodificacion DESC LIMIT 1", nativeQuery = true)
    List<ContractModification> findLatestNativeByContractIdAndAssigneeEntityId(@Param("contractId") Integer contractId,
            @Param("assigneeEntityId") Integer assigneeEntityId);
}
