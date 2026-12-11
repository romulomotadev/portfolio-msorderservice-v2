package github.romulomotadev.msorderservice.exception.handler;

import feign.FeignException;
import feign.RetryableException;

import github.romulomotadev.msorderservice.dto.error.CustomErrorDto;
import github.romulomotadev.msorderservice.dto.error.ValidateErrorDto;
import github.romulomotadev.msorderservice.exception.exceptions.DataDuplicateException;
import github.romulomotadev.msorderservice.exception.exceptions.ResourceNotFoundException;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.net.SocketTimeoutException;
import java.net.http.HttpTimeoutException;
import java.time.Instant;

@ControllerAdvice
public class ControllerExceptionHandler {

    //RECURSO NÂO ENCONTRADO NO FEIGN - 404
    @ExceptionHandler(FeignException.NotFound.class)
    public ResponseEntity<CustomErrorDto> feignNotFound(
            FeignException.NotFound e,
            HttpServletRequest request) {

        HttpStatus status = HttpStatus.NOT_FOUND;

        CustomErrorDto err = new CustomErrorDto(
                Instant.now(),
                status.value(),
                "Resource not found in external service",
                request.getRequestURI()
        );

        return ResponseEntity.status(status).body(err);
    }

    // TRATANDO DEMAIS ERROS 4XX DO FEIGN - 502
    @ExceptionHandler(FeignException.FeignClientException.class)
    public ResponseEntity<CustomErrorDto> feignClientException(
            FeignException.FeignClientException e,
            HttpServletRequest request) {

        HttpStatus status = HttpStatus.BAD_GATEWAY;

        CustomErrorDto err = new CustomErrorDto(
                Instant.now(),
                status.value(),
                "External service rejected the request",
                request.getRequestURI()
        );

        return ResponseEntity.status(status).body(err);
    }

    // QUANDO EUREKA NÃO POSSUIR NENHUMA INSTANCIA DISPONIVEL
    // TRATANDO ERROS 5XX E INDISPONIBILIDADE DO SERVIÇO - 502 e 503
    @ExceptionHandler(FeignException.FeignServerException.class)
    public ResponseEntity<CustomErrorDto> feignServerException(
            FeignException.FeignServerException e,
            HttpServletRequest request) {

        HttpStatus status = e.status() == 503
                ? HttpStatus.SERVICE_UNAVAILABLE
                : HttpStatus.BAD_GATEWAY;

        String message = e.status() == 503
                ? "External service unavailable"
                : "External service failed to process the request";

        CustomErrorDto err = new CustomErrorDto(
                Instant.now(),
                status.value(),
                message,
                request.getRequestURI()
        );

        return ResponseEntity.status(status).body(err);
    }

    // TRATANDO INDISPONIBILIDADE E TIMEOUT - 503 e 504
    @ExceptionHandler(RetryableException.class)
    public ResponseEntity<CustomErrorDto> retryableException(
            RetryableException e,
            HttpServletRequest request) {

        HttpStatus status = HttpStatus.SERVICE_UNAVAILABLE;
        String message = "External service unavailable";

        if (e.getCause() instanceof SocketTimeoutException
                || e.getCause() instanceof HttpTimeoutException) {

            status = HttpStatus.GATEWAY_TIMEOUT;
            message = "External service request timeout";
        }

        CustomErrorDto err = new CustomErrorDto(
                Instant.now(),
                status.value(),
                message,
                request.getRequestURI()
        );

        return ResponseEntity.status(status).body(err);
    }


    // TRATANDO ARGUMENTOS INVÁLIDOS - 400
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<CustomErrorDto> illegalArgumentException(
            IllegalArgumentException e,
            HttpServletRequest request) {

        HttpStatus status = HttpStatus.BAD_REQUEST;

        CustomErrorDto err = new CustomErrorDto(
                Instant.now(),
                status.value(),
                "Invalid argument",
                request.getRequestURI()
        );

        return ResponseEntity.status(status).body(err);
    }

    // TRATANDO ID NÃO ENCONTRADO
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<CustomErrorDto> resourceNotFound(ResourceNotFoundException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        CustomErrorDto err = new CustomErrorDto(
                Instant.now(),
                status.value(),
                e.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(status).body(err);
    }

    // TRATANDO DADOS INVÁLIDOS
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomErrorDto> argumentNotValid(MethodArgumentNotValidException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        ValidateErrorDto err = new ValidateErrorDto(
                Instant.now(),
                status.value(),
                "Argument Not Valid",
                request.getRequestURI()
        );
        for (FieldError f : e.getBindingResult().getFieldErrors()) {
            err.addError(f.getField(), f.getDefaultMessage());
        }

        return ResponseEntity.status(status).body(err);
    }

    // TRATANDO VIOLAÇÕES DE INTEGRIDADE DOS DADOS - 409
    @ExceptionHandler(DataIntegrityViolationException.class)
    private ResponseEntity<CustomErrorDto> dataIntegrityViolationException(DataIntegrityViolationException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.CONFLICT;
        CustomErrorDto err = new CustomErrorDto(
                Instant.now(),
                status.value(),
                "Integrity constraint violation",
                request.getRequestURI()
        );
        return ResponseEntity.status(status).body(err);
    }

    //TRATANDO DADOS DUPLICADOS
    @ExceptionHandler(DataDuplicateException.class)
    private ResponseEntity<CustomErrorDto> dataDuplicateException(DataDuplicateException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.CONFLICT;
        CustomErrorDto err = new CustomErrorDto(
                Instant.now(),
                status.value(),
                e.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(status).body(err);
    }

    // TRATANDO CORPO DA REQUISIÇÃO OU VALORES INVÁLIDOS - 400
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<CustomErrorDto> httpMessageNotReadable(HttpMessageNotReadableException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        CustomErrorDto err = new CustomErrorDto(
                Instant.now(),
                status.value(),
                "Invalid request body or field value",
                request.getRequestURI()
        );
        return ResponseEntity.status(status).body(err);
    }
}