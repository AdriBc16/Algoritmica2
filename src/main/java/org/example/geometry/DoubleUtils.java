package org.example.geometry;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * DoubleUtils
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class DoubleUtils {

    public static Double round(Double value, int quantityDecimals) {
        return BigDecimal.valueOf(value).setScale(quantityDecimals, RoundingMode.HALF_UP).doubleValue();
    }
    public static Double round(Double value) {
        return round(value, 0);
    }

    public static Integer roundToInt(Double value, int quantityDecimals) {
        return BigDecimal.valueOf(value).setScale(quantityDecimals, RoundingMode.HALF_UP).intValue();
    }
    public static Integer roundToInt(Double value) {
        return roundToInt(value, 0);
    }

    public static Double getParteEntera(Double numero) {
        String numeroStr = String.valueOf(numero);
        String entero = numeroStr.substring(0, numeroStr.indexOf("."));
        return entero.isEmpty() ? 0.0 : Double.parseDouble(entero);
    }

    public static Double getParteDecimal(Double numero) {
        String numeroStr = String.valueOf(numero);
        String decimal = numeroStr.substring(numeroStr.indexOf(".") + 1);
        return decimal.isEmpty() ? 0.0 : Double.parseDouble(decimal);
    }

    public static Double getParteDecimal1erDigito(Double numero) {
        String numeroStr = String.valueOf(numero);
        String decimal = numeroStr.substring(numeroStr.indexOf(".") + 1);
        return decimal.isEmpty() ? 0.0 : Double.parseDouble(""+decimal.charAt(0));
    }

}
