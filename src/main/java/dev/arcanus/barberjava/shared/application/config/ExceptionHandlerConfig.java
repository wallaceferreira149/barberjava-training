package dev.arcanus.barberjava.shared.application.config;

import dev.arcanus.barberjava.shared.domain.exceptions.BarberIllegalArgumentException;
import dev.arcanus.barberjava.shared.domain.exceptions.BarberNotFoundException;
import dev.arcanus.barberjava.shared.domain.exceptions.GlobalBarberException;
import dev.arcanus.barberjava.shared.infra.models.http.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.net.URI;
import java.time.Instant;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ExceptionHandlerConfig extends ResponseEntityExceptionHandler {

    @ExceptionHandler(BarberIllegalArgumentException.class)
    public ProblemDetail handleBarberIllegalArgument(BarberIllegalArgumentException exception) {
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problemDetail.setDetail(exception.getMessage());
        problemDetail.setTitle("Argumento Inválido");
        return problemDetail;
    }

    @ExceptionHandler(BarberNotFoundException.class)
    public ProblemDetail handleBarberNotFoundException(BarberNotFoundException exception, HttpServletRequest request) {
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        problemDetail.setTitle("Recurso não encontrado");
        problemDetail.setDetail(exception.getMessage());
        problemDetail.setInstance(URI.create(request.getRequestURI()));
        return problemDetail;
    }

    @ExceptionHandler(GlobalBarberException.class)
    public ProblemDetail handleGlobalBarberException(GlobalBarberException exception, HttpServletRequest request) {
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        problemDetail.setTitle("Barber Java - Internal Server Error");
        problemDetail.setDetail(exception.getMessage());
        problemDetail.setInstance(URI.create(request.getRequestURL().toString()));
        return problemDetail;
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {

        ProblemDetail problem = ProblemDetail.forStatus(status);
        problem.setTitle("Dados inválidos na requisição");

        var errors = ex.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(FieldError::getField, FieldError::getDefaultMessage));

        problem.setProperty("invalid_fields", errors); // Adiciona campos extras na RFC 7807

        return handleExceptionInternal(ex, problem, headers, status, request);
    }

    @Override
    protected ResponseEntity<Object> handleExceptionInternal(
            Exception ex, Object body, HttpHeaders headers, HttpStatusCode status, WebRequest request) {

        // Se o corpo for nulo (erros padrão do Spring), criamos um ProblemDetail básico
        if (body == null) {
            body = ProblemDetail.forStatus(status);
        }

        // Se o corpo for um ProblemDetail (seja o que criamos ou o que o Spring gerou)
        if (body instanceof ProblemDetail problem) {
            // Injetamos metadados de mercado para Observabilidade
            problem.setProperty("timestamp", Instant.now());
            problem.setProperty("correlation_id", request.getHeader("X-Correlation-ID"));
            problem.setProperty("service_name", "barber-catalog-service");

            // Dica de Ouro: Em DEV, você pode injetar a StackTrace se desejar
//             if (isDevelopmentProfile) { problem.setProperty("stack", ex.getMessage()); }
        }

        return super.handleExceptionInternal(ex, body, headers, status, request);
    }
}
