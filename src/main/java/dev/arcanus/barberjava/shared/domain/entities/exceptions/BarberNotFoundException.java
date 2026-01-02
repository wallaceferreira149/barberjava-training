package dev.arcanus.barberjava.shared.domain.entities.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class BarberNotFoundException extends GlobalBarberException {

    private String message;

    public BarberNotFoundException(String message) {
        super(message);
    }

    @Override
    public ProblemDetail toProblemDetail() {
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        problemDetail.setTitle("Resource Not Found");
        problemDetail.setDetail(message);
        return problemDetail;
    }
}
