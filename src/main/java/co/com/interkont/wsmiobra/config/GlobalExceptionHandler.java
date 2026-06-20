package co.com.interkont.wsmiobra.config;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import co.com.interkont.wsmiobra.models.ResponseGeneric;
import co.com.interkont.wsmiobra.reporting.ReportDataNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ReportDataNotFoundException.class)
    public ResponseEntity<ResponseGeneric> handleReportDataNotFound(ReportDataNotFoundException ex) {
        ResponseGeneric response = new ResponseGeneric();
        response.setStatus(false);
        response.setStatusText("Error");
        response.setMessage(safeMessage(ex, "No se encontraron datos para el reporte solicitado."));
        return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseGeneric> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();
        String message;
        if (fieldErrors == null || fieldErrors.isEmpty()) {
            message = "Los datos enviados no son validos.";
        } else {
            StringBuilder msgBuilder = new StringBuilder();
            for (FieldError error : fieldErrors) {
                if (error == null) {
                    continue;
                }
                String text = error.getDefaultMessage();
                if (text == null || text.trim().isEmpty()) {
                    continue;
                }
                if (msgBuilder.indexOf(text.trim()) >= 0) {
                    continue;
                }
                if (msgBuilder.length() > 0) {
                    msgBuilder.append(" ");
                }
                msgBuilder.append(text.trim());
            }
            message = msgBuilder.length() > 0 ? msgBuilder.toString() : "Los datos enviados no son validos.";
        }

        ResponseGeneric response = new ResponseGeneric();
        response.setStatus(false);
        response.setStatusText("Error");
        response.setMessage(message);
        return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ResponseGeneric> handleIllegalArgument(IllegalArgumentException ex) {
        ResponseGeneric response = new ResponseGeneric();
        response.setStatus(false);
        response.setStatusText("Error");
        response.setMessage(safeMessage(ex, "Los datos enviados no son válidos."));
        return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ResponseGeneric> handleIllegalState(IllegalStateException ex) {
        ResponseGeneric response = new ResponseGeneric();
        response.setStatus(false);
        response.setStatusText("Error");
        response.setMessage(safeMessage(ex, "Ocurrió un error interno al procesar la solicitud."));
        return new ResponseEntity<ResponseGeneric>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseGeneric> handleUnhandled(Exception ex) {
        ResponseGeneric response = new ResponseGeneric();
        response.setStatus(false);
        response.setStatusText("Error");
        response.setMessage("Ocurrió un error interno no controlado.");
        return new ResponseEntity<ResponseGeneric>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private String safeMessage(Exception ex, String fallback) {
        if (ex == null || ex.getMessage() == null || ex.getMessage().trim().isEmpty()) {
            return fallback;
        }
        return ex.getMessage().trim();
    }
}
