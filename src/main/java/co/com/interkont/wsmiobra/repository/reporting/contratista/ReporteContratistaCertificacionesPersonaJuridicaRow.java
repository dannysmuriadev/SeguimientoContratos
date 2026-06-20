package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.time.LocalDateTime;

/** Proyección BIRT {@code Consolidado_aportes_juridica}. */
public interface ReporteContratistaCertificacionesPersonaJuridicaRow {

    String getPeriodo();

    LocalDateTime getFechaCertificacion();

    String getQuienExpide();

    String getNumeroIdentificacionExpide();

    String getTarjetaProfesional();
}
