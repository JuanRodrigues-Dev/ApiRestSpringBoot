package juanrodriguesdev.springboot.util;

import juanrodriguesdev.springboot.exception.UnsupportedMathOperationException;

public class NumberConverter {

    public static Double convertToDouble(String strNumber) {
        if (strNumber == null || strNumber.isBlank()) {
            throw new UnsupportedMathOperationException("Invalid number: null or empty");
        }
        String number = strNumber.replace(",", ".");
        if (!isNumeric(number)) {
            throw new UnsupportedMathOperationException("Invalid number: " + strNumber);
        }
        return Double.parseDouble(number);
    }

    public static boolean isNumeric(String strNumber) {
        if (strNumber == null || strNumber.isBlank()) {
            return false;
        }
        String number = strNumber.replace(",", ".");
        return number.matches("[-+]?\\d*\\.?\\d+");
    }
}
