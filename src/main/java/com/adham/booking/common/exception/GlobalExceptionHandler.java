package com.adham.booking.common.exception;

import com.adham.booking.common.ApiResponse.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusinessException(BusinessException ex) {

        log.warn("Business exception occurred. ErrorCode: {}, Message: {}",
                ex.getErrorCode(),
                ex.getMessage());

        ApiResponse<Void> response = ApiResponse.error(ex.getMessage(), ex.getErrorCode().name());

        return ResponseEntity.status(ex.getHttpStatus()).body(response);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){

        Map<String, String> errors = new LinkedHashMap<>(); // preserve order

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.putIfAbsent(
                                error.getField(),
                                error.getDefaultMessage()
                        )
                );

        ApiResponse<Map<String, String>> response = ApiResponse.error(
                "Request validation failed",
                ErrorCode.VALIDATION_ERROR.name(),
                errors
        );

        return ResponseEntity.badRequest().body(response);
    }
    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleHandlerMethodValidationException(HandlerMethodValidationException ex){
        log.warn(
                "Handler method validation exception occurred. Message: {}",
                ex.getMessage()
        );
        Map<String, String> errors = new LinkedHashMap<>(); // preserve order

        ex.getParameterValidationResults()

                .forEach(result ->
                        {
                            String parameterName = result.getMethodParameter().getParameterName();

                            if(parameterName==null) {
                                parameterName = "parameter";
                            }
                            String finalParameterName = parameterName;
                            result.getResolvableErrors().forEach(error ->
                                    errors.putIfAbsent(
                                            finalParameterName,
                                            error.getDefaultMessage()
                                    ));
                        }
                );
        ApiResponse<Map<String, String>> response = ApiResponse.error(
                "Request validation failed",
                ErrorCode.VALIDATION_ERROR.name(),
                errors);
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Void>> handleDataIntegrityViolationException(){

        log.warn("Data integrity violation exception occurred");
        ApiResponse<Void> response = ApiResponse.error("Email already exists", ErrorCode.USER_ALREADY_EXISTS.name());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleUnexpectedException(
            Exception exception
    ) {
        log.error("Unexpected exception occurred", exception);

        ApiResponse<Void> response = ApiResponse.error(
                "An unexpected error occurred",
                ErrorCode.INTERNAL_SERVER_ERROR.name()
        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
    }

}
