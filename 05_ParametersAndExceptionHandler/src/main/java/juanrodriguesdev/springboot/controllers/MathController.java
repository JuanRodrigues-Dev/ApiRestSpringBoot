package juanrodriguesdev.springboot.controllers;

import juanrodriguesdev.springboot.exception.UnsupportedMathOperationException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/math")
public class MathController {

    // http://localhost:8080/math/sum/3/5
    @RequestMapping("/sum/{numberOne}/{numberTwo}")
    public Double sum (
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception {
        if (!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedMathOperationException("Invalid number");
        return convertToDouble(numberOne) + convertToDouble(numberTwo);
    }

    @RequestMapping("/substract/{numberOne}/{numberTwo}")
    public double substract(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo) throws Exception {
        if (!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedMathOperationException("Invalid number");
        return convertToDouble(numberOne) - convertToDouble(numberTwo);
    }

    @RequestMapping("/multiply/{numberOne}/{numberTwo}")
    public double multiply(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    )throws Exception {
        if (!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedMathOperationException("Invalid number");
        return convertToDouble(numberOne) * convertToDouble(numberTwo);
    }
    @RequestMapping("/divide/{numberOne}/{numberTwo}")
    public double divide(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    )throws Exception {
        if (!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedMathOperationException("Invalid number");
        if (convertToDouble(numberTwo) == 0) throw new UnsupportedMathOperationException("Division by zero");
        return convertToDouble(numberOne) / convertToDouble(numberTwo);
    }

    @RequestMapping("/mean/{numberOne}/{numberTwo}")
    public double mean(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    )throws Exception {
        if (!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedMathOperationException("Invalid number");
        return (convertToDouble(numberOne) + convertToDouble(numberTwo)) / 2;
    }

    @RequestMapping("/square/{number}")
    public double square(
            @PathVariable("number") String number
    )throws Exception {
        if (!isNumeric(number)) throw new UnsupportedMathOperationException("Invalid number");
        return Math.pow(convertToDouble(number), 2);
    }



    private  Double convertToDouble(String strnumber) {
        if (strnumber == null || strnumber.isEmpty()) throw new UnsupportedMathOperationException("Invalid number");
        String number = strnumber.replace(",", ".");
        return Double.parseDouble(number);
    }

    public boolean isNumeric(String strnumber) {
        if (strnumber == null || strnumber.isEmpty()) return false;
        String number = strnumber.replace(",", ".");
        return (number.matches("[-+]?[0-9]*\\.?[0-9]+")) ;
    }
}
