package com.api.api.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BigDecimalUtil {
    // scale2(): redondeo 2 decimales HALF_UP para puntos/cantidades

    private static final BigDecimal MINIMO = BigDecimal.ZERO;

    public static BigDecimal scale2(BigDecimal valor) {
        return valor.setScale(2, RoundingMode.HALF_UP);
    }

    public static boolean compararMinimo(BigDecimal puntos){
        return puntos.compareTo(MINIMO) <= 0;
    }
}
