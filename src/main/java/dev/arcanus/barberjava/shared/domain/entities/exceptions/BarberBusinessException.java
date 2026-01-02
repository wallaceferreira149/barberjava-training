package dev.arcanus.barberjava.shared.domain.entities.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class BarberBusinessException extends GlobalBarberException {

    private String message;

    public BarberBusinessException(String message) {
        super(message);
    }

    @Override
    public ProblemDetail toProblemDetail() {
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problemDetail.setTitle("Barber Java - Business Error");
        problemDetail.setDetail(message);
        return problemDetail;
    }

}
