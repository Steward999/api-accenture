package com.accenture.franchise.presentation.handler;

import com.accenture.franchise.domain.exception.BranchNotFoundException;
import com.accenture.franchise.domain.exception.DomainException;
import com.accenture.franchise.domain.exception.DuplicateNameException;
import com.accenture.franchise.domain.exception.FranchiseNotFoundException;
import com.accenture.franchise.domain.exception.InvalidStockException;
import com.accenture.franchise.domain.exception.ProductNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.server.ServerWebInputException;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /** Errores de validación de DTO (@Valid / @Validated). */
    @ExceptionHandler(WebExchangeBindException.class)
    public ResponseEntity<ErrorResponse> handleValidation(WebExchangeBindException ex) {
        List<ErrorResponse.FieldError> fieldErrors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(e -> new ErrorResponse.FieldError(e.getField(), e.getDefaultMessage()))
                .toList();

        return ResponseEntity.badRequest().body(new ErrorResponse(
                400, "Bad Request", "Errores de validación", Instant.now(), fieldErrors));
    }

    /** UUID inválido u otros errores de conversión de tipo en path/query variables. */
    @ExceptionHandler(ServerWebInputException.class)
    public ResponseEntity<ErrorResponse> handleInputException(ServerWebInputException ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(
                400, "Bad Request", "Parámetro de entrada inválido: " + ex.getReason(),
                Instant.now(), null));
    }

    /** Recursos no encontrados. */
    @ExceptionHandler({FranchiseNotFoundException.class, BranchNotFoundException.class, ProductNotFoundException.class})
    public ResponseEntity<ErrorResponse> handleNotFound(DomainException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse(
                404, "Not Found", ex.getMessage(), Instant.now(), null));
    }

    /** Nombre duplicado dentro del mismo contexto. */
    @ExceptionHandler(DuplicateNameException.class)
    public ResponseEntity<ErrorResponse> handleDuplicate(DuplicateNameException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErrorResponse(
                409, "Conflict", ex.getMessage(), Instant.now(), null));
    }

    /** Stock negativo u otras violaciones de invariantes del dominio. */
    @ExceptionHandler(InvalidStockException.class)
    public ResponseEntity<ErrorResponse> handleInvalidStock(InvalidStockException ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(
                400, "Bad Request", ex.getMessage(), Instant.now(), null));
    }

    /** Violaciones genéricas del dominio. */
    @ExceptionHandler(DomainException.class)
    public ResponseEntity<ErrorResponse> handleDomainException(DomainException ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(
                400, "Bad Request", ex.getMessage(), Instant.now(), null));
    }

    /** Segunda línea de defensa: constraints de la base de datos (UNIQUE, CHECK). */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrity(DataIntegrityViolationException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErrorResponse(
                409, "Conflict", "El nombre ya existe en este contexto", Instant.now(), null));
    }

    /** Fallback para errores no controlados. */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ErrorResponse(
                500, "Internal Server Error", "Error interno del servidor", Instant.now(), null));
    }
}
