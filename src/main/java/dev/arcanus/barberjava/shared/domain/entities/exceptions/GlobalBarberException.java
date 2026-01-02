package dev.arcanus.barberjava.shared.domain.entities.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class GlobalBarberException extends RuntimeException {

    public GlobalBarberException(String message) {
        super(message);
    }

    public ProblemDetail toProblemDetail() {
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        problemDetail.setTitle("Barber Java - Internal Server Error");
        problemDetail.setDetail(getMessage());
        return problemDetail;
    }
}