package co.com.interkont.wsmiobra.repository.projection;

import java.util.Date;

public interface PaymentTrackingInitializerContextView {

    Integer getIntidcontrato();

    Integer getInttipocontrato();

    String getStrdesctipocontrato();

    Integer getIntTipoPersonaJuridica();

    Integer getIntcodigo();
    
    Integer getIntidsupervisor();
    
    Date getDatefechaini();
    
    Date getDatefechafin();
    
    Double getNumvlrcontrato();

    Integer getDateidtipofuentecontrato();

    Integer getDateidlineacontrato();

}
