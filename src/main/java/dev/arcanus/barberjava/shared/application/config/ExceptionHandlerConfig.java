package dev.arcanus.barberjava.shared.application.config;

import dev.arcanus.barberjava.shared.domain.exceptions.BarberIllegalArgumentException;
import dev.arcanus.barberjava.shared.domain.exceptions.GlobalBarberException;
import dev.arcanus.barberjava.shared.infra.models.http.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;

@RestControllerAdvice
public class ExceptionHandlerConfig {

    @ExceptionHandler(BarberIllegalArgumentException.class)
    public ResponseEntity<ApiResponse<ProblemDetail>> handleBarberIllegalArgument(BarberIllegalArgumentException exception, HttpServletRequest request) {
        ProblemDetail problemDetail = exception.toProblemDetail();
        problemDetail.setInstance(URI.create(request.getRequestURI()));
        return ResponseEntity.status(problemDetail.getStatus()).body(ApiResponse.error(problemDetail.getDetail(), problemDetail.getInstance()));
    }


    @ExceptionHandler(GlobalBarberException.class)
    public ResponseEntity<ApiResponse<ProblemDetail>> handleGlobalBarberException(GlobalBarberException exception, HttpServletRequest request) {
        ProblemDetail problemDetail = exception.toProblemDetail();
        problemDetail.setTitle("Barber Java - Internal Server Error");
        problemDetail.setDetail(exception.getMessage());
        problemDetail.setInstance(URI.create(request.getRequestURL().toString()));
        return ResponseEntity.status(problemDetail.getStatus()).body(ApiResponse.error(problemDetail.getDetail(), problemDetail.getInstance()));
    }
}
