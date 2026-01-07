package dev.arcanus.barberjava.shared.domain.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class BarberNotFoundException extends GlobalBarberException {

    public BarberNotFoundException(String message) {
        super(message);
    }

}
