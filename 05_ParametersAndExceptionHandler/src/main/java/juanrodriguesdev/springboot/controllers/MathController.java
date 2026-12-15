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
