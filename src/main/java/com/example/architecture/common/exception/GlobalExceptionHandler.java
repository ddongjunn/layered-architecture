package com.example.architecture.common.exception;

import com.example.architecture.common.response.ApiResponse;
import com.example.architecture.common.response.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusinessException(
            BusinessException exception,
            HttpServletRequest request
    ) {
        List<String> details = exception instanceof ValidationException validationException
                ? validationException.getDetails()
                : List.of();

        ErrorResponse error = new ErrorResponse(
                exception.getErrorCode().getCode(),
                exception.getMessage(),
                details,
                request.getRequestURI(),
                Instant.now()
        );
        return ResponseEntity.status(exception.getErrorCode().getStatus()).body(ApiResponse.failure(error));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException exception,
            HttpServletRequest request
    ) {
        List<String> details = exception.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .toList();
        ErrorResponse error = new ErrorResponse(
                ErrorCode.INVALID_REQUEST.getCode(),
                ErrorCode.INVALID_REQUEST.getMessage(),
                details,
                request.getRequestURI(),
                Instant.now()
        );
        return ResponseEntity.badRequest().body(ApiResponse.failure(error));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(Exception exception, HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse(
                ErrorCode.INTERNAL_ERROR.getCode(),
                ErrorCode.INTERNAL_ERROR.getMessage(),
                List.of(exception.getClass().getSimpleName()),
                request.getRequestURI(),
                Instant.now()
        );
        return ResponseEntity.internalServerError().body(ApiResponse.failure(error));
    }
}
