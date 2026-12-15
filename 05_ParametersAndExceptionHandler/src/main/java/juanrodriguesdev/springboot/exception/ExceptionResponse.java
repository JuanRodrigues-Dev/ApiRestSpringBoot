package juanrodriguesdev.springboot.exception;

import java.util.Date;

public record ExceptionResponse(Date tiemstamp, String message, String details) {
}
