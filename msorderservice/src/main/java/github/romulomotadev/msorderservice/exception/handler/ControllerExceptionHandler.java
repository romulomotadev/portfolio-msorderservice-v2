package github.romulomotadev.msorderservice.exception.handler;

import feign.FeignException;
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

import java.time.Instant;

@ControllerAdvice
public class ControllerExceptionHandler {

    // TRATANDO FEIGN
    @ExceptionHandler(FeignException.FeignClientException.class)
    public ResponseEntity<CustomErrorDto> feignClientException(FeignException.FeignClientException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.NOT_FOUND;

        System.out.println(
                "FEIGN ERROR - STATUS: " + e.status()
                        + " | REQUEST: " + e.request().httpMethod()
                        + " " + e.request().url()
        );

        CustomErrorDto err = new CustomErrorDto(
                Instant.now(),
                status.value(),
                "Not found",
                request.getRequestURI()
        );
        return ResponseEntity.status(status).body(err);
    }

    // TRATADO PRODUTO IGUAL OU MENOR QUE ZERO
    // TRATANDO FEIGN
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<CustomErrorDto> IllegalArgumentException(IllegalArgumentException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        CustomErrorDto err = new CustomErrorDto(
                Instant.now(),
                status.value(),
                "Item quantity must be greater than zero",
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

    //TRATANDO DADOS DUPLICADOS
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

    //TRATANDO REQUEST STATUS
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