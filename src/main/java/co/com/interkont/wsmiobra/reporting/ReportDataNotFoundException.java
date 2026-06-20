package co.com.interkont.wsmiobra.reporting;

/**
 * No se encontraron datos para la clave de negocio indicada (vista/consulta vacía).
 */
public class ReportDataNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ReportDataNotFoundException(String message) {
        super(message);
    }

    public ReportDataNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
