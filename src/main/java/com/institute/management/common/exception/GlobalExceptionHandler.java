package com.institute.management.common.exception;

import com.institute.management.common.response.ApiErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.dao.DataIntegrityViolationException;

import java.time.Instant;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

@ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleStudentNotFound(StudentNotFoundException exception, HttpServletRequest request){

    ApiErrorResponse response = new ApiErrorResponse(Instant.now(),HttpStatus.NOT_FOUND.value(),"Not Found", exception.getMessage(),request.getRequestURI(),null);

    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ApiErrorResponse> handleDuplicateResource(DuplicateResourceException exception, HttpServletRequest request){

        ApiErrorResponse response = new ApiErrorResponse(Instant.now(),HttpStatus.CONFLICT.value(),"Conflict", exception.getMessage(),request.getRequestURI(),null);

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidationErrors(MethodArgumentNotValidException exception, HttpServletRequest request){

        Map<String,String> validationErrors = exception.getBindingResult()
                                                        .getFieldErrors()
                                                        .stream()
                                                        .collect(Collectors.toMap(error -> error.getField(),error -> error.getDefaultMessage(),(existing,replacement) -> existing));
        ApiErrorResponse response = new ApiErrorResponse(Instant.now(),HttpStatus.BAD_REQUEST.value(),"Bad Request","Request validation failed", request.getRequestURI(),validationErrors);

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleUnexpectedException(Exception exception, HttpServletRequest request){

        ApiErrorResponse response = new ApiErrorResponse(Instant.now(),HttpStatus.INTERNAL_SERVER_ERROR.value(),"Internal Server Error","An unexpected error occurred",request.getRequestURI(),null);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiErrorResponse> handleDatabaseConflict(DataIntegrityViolationException exception, HttpServletRequest request){

        ApiErrorResponse response = new ApiErrorResponse(Instant.now(),HttpStatus.CONFLICT.value(),"Conflict","A database constraint was violated",request.getRequestURI(),null);

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
}
