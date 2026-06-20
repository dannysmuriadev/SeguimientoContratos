package co.com.interkont.wsmiobra.reporting;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convierte montos en pesos colombianos a texto (sustituto de {@code f_convnl} BIRT).
 */
public final class MontoEnLetrasEs {

    private static final String[] UNIDADES = {
            "", "uno", "dos", "tres", "cuatro", "cinco", "seis", "siete", "ocho", "nueve", "diez",
            "once", "doce", "trece", "catorce", "quince", "dieciséis", "diecisiete", "dieciocho",
            "diecinueve", "veinte", "veintiuno", "veintidós", "veintitrés", "veinticuatro",
            "veinticinco", "veintiséis", "veintisiete", "veintiocho", "veintinueve"
    };

    private static final String[] DECENAS = {
            "", "", "veinte", "treinta", "cuarenta", "cincuenta", "sesenta", "setenta", "ochenta", "noventa"
    };

    private static final String[] CENTENAS = {
            "", "ciento", "doscientos", "trescientos", "cuatrocientos", "quinientos",
            "seiscientos", "setecientos", "ochocientos", "novecientos"
    };

    private MontoEnLetrasEs() {
    }

    public static String convert(BigDecimal valor) {
        if (valor == null) {
            return "";
        }
        long pesos = valor.setScale(0, RoundingMode.HALF_UP).longValue();
        return convert(pesos);
    }

    public static String convert(long pesos) {
        if (pesos == 0) {
            return "cero pesos";
        }
        if (pesos < 0) {
            return "menos " + convert(-pesos);
        }
        String texto = convertirEntero(pesos).trim();
        if (texto.isEmpty()) {
            return "cero pesos";
        }
        return texto + (pesos == 1 ? " peso" : " pesos");
    }

    private static String convertirEntero(long n) {
        if (n == 0) {
            return "";
        }
        if (n < 30) {
            return UNIDADES[(int) n];
        }
        if (n < 100) {
            int d = (int) (n / 10);
            int r = (int) (n % 10);
            if (n <= 29) {
                return UNIDADES[(int) n];
            }
            if (r == 0) {
                return DECENAS[d];
            }
            return DECENAS[d] + " y " + UNIDADES[r];
        }
        if (n == 100) {
            return "cien";
        }
        if (n < 1000) {
            int c = (int) (n / 100);
            int resto = (int) (n % 100);
            String base = c == 1 && resto == 0 ? "cien" : CENTENAS[c];
            return resto == 0 ? base : base + " " + convertirEntero(resto);
        }
        if (n < 1_000_000) {
            int miles = (int) (n / 1000);
            int resto = (int) (n % 1000);
            String mil = miles == 1 ? "mil" : convertirEntero(miles) + " mil";
            return resto == 0 ? mil : mil + " " + convertirEntero(resto);
        }
        if (n < 1_000_000_000L) {
            long millones = n / 1_000_000;
            int resto = (int) (n % 1_000_000);
            String millon = millones == 1 ? "un millón" : convertirEntero(millones) + " millones";
            return resto == 0 ? millon : millon + " " + convertirEntero(resto);
        }
        long milesMillones = n / 1_000_000_000L;
        long resto = n % 1_000_000_000L;
        String texto = convertirEntero(milesMillones) + " mil millones";
        return resto == 0 ? texto : texto + " " + convertirEntero(resto);
    }
}
