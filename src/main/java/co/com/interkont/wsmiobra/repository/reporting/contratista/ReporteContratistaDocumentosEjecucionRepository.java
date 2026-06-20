package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Documentos_ejecucion}. */
public interface ReporteContratistaDocumentosEjecucionRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT ROW_NUMBER() OVER (ORDER BY id ASC) || '. ' || nombre_archivo AS docCuenta "
                    + "FROM seguimientos.payment_tracking_contractor_signature_documents doc "
                    + "WHERE doc.report_id = CAST(?1 AS INTEGER) AND doc.tipo_documento = 'execution_support'",
            nativeQuery = true)
    List<ReporteContratistaDocumentosEjecucionRow> findByReportId(Integer reportId);
}
