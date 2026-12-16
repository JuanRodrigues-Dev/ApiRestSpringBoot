package juanrodriguesdev.springboot.controllers;

import juanrodriguesdev.springboot.exception.UnsupportedMathOperationException;
import juanrodriguesdev.springboot.service.MathService;
import juanrodriguesdev.springboot.util.NumberConverter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/math")
public class MathController {

    private final MathService mathService;

    public MathController(MathService mathService) {
        this.mathService = mathService;
    }

    @GetMapping("/sum/{numberOne}/{numberTwo}")
    public Double sum(
            @PathVariable String numberOne,
            @PathVariable String numberTwo) {
        return mathService.sum(
                NumberConverter.convertToDouble(numberOne),
                NumberConverter.convertToDouble(numberTwo)
        );
    }

    @GetMapping("/subtract/{numberOne}/{numberTwo}")
    public Double subtract(
            @PathVariable String numberOne,
            @PathVariable String numberTwo) {
        return mathService.subtract(
                NumberConverter.convertToDouble(numberOne),
                NumberConverter.convertToDouble(numberTwo)
        );
    }

    @GetMapping("/multiply/{numberOne}/{numberTwo}")
    public Double multiply(
            @PathVariable String numberOne,
            @PathVariable String numberTwo) {
        return mathService.multiply(
                NumberConverter.convertToDouble(numberOne),
                NumberConverter.convertToDouble(numberTwo)
        );
    }

    @GetMapping("/divide/{numberOne}/{numberTwo}")
    public Double divide(
            @PathVariable String numberOne,
            @PathVariable String numberTwo) {
        Double divisor = NumberConverter.convertToDouble(numberTwo);
        if (divisor == 0) {
            throw new UnsupportedMathOperationException("Division by zero is not allowed");
        }
        return mathService.divide(
                NumberConverter.convertToDouble(numberOne),
                divisor
        );
    }

    @GetMapping("/mean/{numberOne}/{numberTwo}")
    public Double mean(
            @PathVariable String numberOne,
            @PathVariable String numberTwo) {
        return mathService.mean(
                NumberConverter.convertToDouble(numberOne),
                NumberConverter.convertToDouble(numberTwo)
        );
    }

    @GetMapping("/square/{number}")
    public Double square(@PathVariable String number) {
        return mathService.square(NumberConverter.convertToDouble(number));
    }
}
