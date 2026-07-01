package co.com.interkont.wsmiobra.reporting;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Locale;

/**
 * Formato común para secciones del reporte contratista (PDF).
 */
public final class ReportingFormatUtils {

    private static final String EMPTY = "—";
    private static final DecimalFormat MONEDA;

    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.forLanguageTag("es-CO"));
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        MONEDA = new DecimalFormat("$ #,##0.00", symbols);
    }

    private ReportingFormatUtils() {
    }

    public static String txt(String value) {
        return value != null && !value.trim().isEmpty() ? value.trim() : EMPTY;
    }

    public static String noAplica(String value) {
        return value != null && !value.trim().isEmpty() ? value.trim() : "No aplica";
    }

    public static String formatFecha(LocalDate fecha) {
        if (fecha == null) {
            return EMPTY;
        }
        return String.format("%02d/%02d/%04d", fecha.getDayOfMonth(), fecha.getMonthValue(), fecha.getYear());
    }

    public static String formatFecha(Date fecha) {
        if (fecha == null) {
            return EMPTY;
        }
        return formatFecha(fecha.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
    }

    public static String formatFecha(java.sql.Date fecha) {
        if (fecha == null) {
            return EMPTY;
        }
        return formatFecha(fecha.toLocalDate());
    }

    public static String formatMoneda(BigDecimal valor) {
        if (valor == null) {
            return EMPTY;
        }
        return MONEDA.format(valor);
    }

    public static String formatMoneda(Number valor) {
        if (valor == null) {
            return EMPTY;
        }
        return formatMoneda(BigDecimal.valueOf(valor.doubleValue()));
    }

    public static String siNo(Boolean value) {
        if (value == null) {
            return EMPTY;
        }
        return Boolean.TRUE.equals(value) ? "Sí" : "No";
    }

    public static String siNoString(String siNo) {
        return txt(siNo);
    }

    public static String tipoContratistaEtiqueta(Integer tipoPersonaJuridica) {
        if (tipoPersonaJuridica == null) {
            return EMPTY;
        }
        if (tipoPersonaJuridica == 1) {
            return "Persona jurídica";
        }
        if (tipoPersonaJuridica == 2) {
            return "Persona natural";
        }
        return String.valueOf(tipoPersonaJuridica);
    }

    public static String concatFechas(LocalDate inicio, LocalDate fin) {
        if (inicio == null && fin == null) {
            return EMPTY;
        }
        if (inicio == null) {
            return formatFecha(fin);
        }
        if (fin == null) {
            return formatFecha(inicio);
        }
        return formatFecha(inicio) + " - " + formatFecha(fin);
    }
}
