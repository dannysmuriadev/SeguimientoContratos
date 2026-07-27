package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;
import co.com.interkont.wsmiobra.repository.projection.PaymentTrackingInitializerContextView;
import co.com.interkont.wsmiobra.repository.projection.PaymentTrackingInitializerSupportAssignmentView;

@Repository
public interface PaymentTrackingInitializerRepository extends JpaRepository<PaymentTrackingReport, Integer> {

    @Query(value = "SELECT v.intidcontrato, "
            + "v.inttipocontrato, "
            + "v.strdesctipocontrato, "
            + "v.int_tipo_persona_juridica AS intTipoPersonaJuridica , "
            + "v.intcodigo,v.intidsupervisor, v.datefechaini, v.datefechafin, v.numvlrcontrato, "
            + "v.id_tipo_fuente_contrato AS dateidtipofuentecontrato, v.id_linea_contrato AS dateidlineacontrato "
            + "FROM seguimientos.v_payment_tracking_initializer_context v "
            + "WHERE CAST(v.intidcontrato AS varchar) = ?1 "
            + "LIMIT 1", nativeQuery = true)
    List<PaymentTrackingInitializerContextView> findInitializationContextByContractId(String contratoId);

    @Query(value = "SELECT tr.intcodigo AS thirdPartyId, "
            + "fsc.id_tipo_apoyo AS supportTypeId, "
            + "ju.usu_id AS userId, tr.int_tipo_persona_juridica AS intTipoPersonaJuridica "
            + "FROM public.form_supervisor_contrato fsc "
            + "JOIN autenticacion.tercero tr ON fsc.supervisor_id = tr.intcodigo "
            + "LEFT JOIN autenticacion.jsf_usuario ju ON ju.usu_ter_cdigo = tr.intcodigo "
            + "WHERE CAST(fsc.contrato_id AS varchar) = ?1", nativeQuery = true)
    List<PaymentTrackingInitializerSupportAssignmentView> findSupportAssignmentsByContractId(String contratoId);
}
