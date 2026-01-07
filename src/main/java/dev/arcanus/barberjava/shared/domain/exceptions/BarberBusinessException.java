package dev.arcanus.barberjava.shared.domain.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class BarberBusinessException extends GlobalBarberException {

    public BarberBusinessException(String message) {
        super(message);
    }

}
