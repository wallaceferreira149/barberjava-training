package dev.arcanus.barberjava.shared.domain.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class BarberIllegalArgumentException extends GlobalBarberException {

    private String message;

    public BarberIllegalArgumentException(String message) {
        super(message);
        this.message = message;
    }

    @Override
    public ProblemDetail toProblemDetail() {
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.UNPROCESSABLE_CONTENT);
        problemDetail.setTitle("Barber Java - Illegal Argument");
        problemDetail.setDetail(message);
        return problemDetail;
    }
}
