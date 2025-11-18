package com.sarvika.erpmanagement.exception.handler;

import com.sarvika.erpmanagement.dto.response.ApiResponse;
import com.sarvika.erpmanagement.exception.BadRequestException;
import com.sarvika.erpmanagement.exception.ResourceAlreadyExistsException;
import com.sarvika.erpmanagement.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Global exception handler to handle exceptions thrown in controllers.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles ResourceNotFoundException and returns a 404 Not Found response.
     *
     * @param ex the ResourceNotFoundException
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> resolveException(ResourceNotFoundException ex) {
        return new ResponseEntity<>(ApiResponse.builder()
                .message(ex.getMessage())
                .success(Boolean.FALSE)
                .httpStatus(String.valueOf(HttpStatus.NOT_FOUND))
                .build(), HttpStatus.NOT_FOUND);
    }

    /**
     * Handles ResourceAlreadyExistsException and returns a 400 Bad Request response.
     *
     * @param ex the ResourceAlreadyExistsException
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity<ApiResponse> resolveException(ResourceAlreadyExistsException ex) {
        return new ResponseEntity<>(ApiResponse.builder()
                .message(ex.getMessage())
                .success(Boolean.FALSE)
                .httpStatus(String.valueOf(HttpStatus.BAD_REQUEST))
                .build(), HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles BadRequestException and returns a 400 Bad Request response.
     *
     * @param ex the BadRequestException
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponse> resolveException(BadRequestException ex) {
        return new ResponseEntity<>(ApiResponse.builder()
                .message(ex.getMessage())
                .success(Boolean.FALSE)
                .httpStatus(String.valueOf(HttpStatus.BAD_REQUEST))
                .build(), HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles MethodArgumentNotValidException and returns a 400 Bad Request response with validation errors.
     *
     * @param ex the MethodArgumentNotValidException
     * @return ResponseEntity with error details
     */
    /**
     * Handles MethodArgumentNotValidException and returns a 400 Bad Request response with validation errors.
     *
     * @param ex the MethodArgumentNotValidException
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> resolveException(MethodArgumentNotValidException ex) {

        Map<String, String> errors = ex.getBindingResult().getFieldErrors()
                .stream()
                .collect(Collectors.toMap(
                        fieldError -> fieldError.getField(),
                        fieldError -> fieldError.getDefaultMessage(),
                        (existing, replacement) -> existing // keep the first error message
                ));

        ApiResponse apiResponse = new ApiResponse(
                "Validation failed",
                false,
                String.valueOf(HttpStatus.BAD_REQUEST),
                Map.of("errors", errors)
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiResponse);
    }

    /**
     * Handles HttpRequestMethodNotSupportedException.
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ApiResponse> resolveException(HttpRequestMethodNotSupportedException ex) {
        return new ResponseEntity<>(ApiResponse.builder()
                .message(ex.getMessage())
                .success(Boolean.FALSE)
                .httpStatus(String.valueOf(HttpStatus.METHOD_NOT_ALLOWED))
                .build(), HttpStatus.METHOD_NOT_ALLOWED);
    }
}
