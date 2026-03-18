package com.management.hospital.exception;

import com.management.hospital.util.ApiResponse;
import com.management.hospital.util.ApiStatus;
import com.management.hospital.util.ResponseUtil;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.lang.Exception;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleResourceNotFound(ResourceNotFoundException exception){
        return ResponseUtil.build(ApiStatus.NOT_FOUND, exception.getMessage(), null);
    }
    @ExceptionHandler(InvalidOperationException.class)
    public ResponseEntity<ApiResponse<Object>> handleInvalidOperation(InvalidOperationException exception){
        return ResponseUtil.build(ApiStatus.BAD_REQUEST, exception.getMessage(), null);
    }
    @ExceptionHandler(InvalidFormatException.class)
    public ResponseEntity<ApiResponse<Object>> handleInvalidDate(InvalidFormatException exception){
        return ResponseUtil.build(ApiStatus.BAD_REQUEST, "Enter date format as dd-mm-yyyy", null);
    }
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Object>> handleDateParseError(HttpMessageNotReadableException exception){
        return ResponseUtil.build(ApiStatus.BAD_REQUEST,"Enter date format as dd-mm-yyyy",null);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Object>> handleUniqueConstraint(DataIntegrityViolationException exception){
        return ResponseUtil.build(ApiStatus.BAD_REQUEST,"Enter unique value",null);
    }

    @ExceptionHandler(DuplicatePhoneException.class)
    public ResponseEntity<ApiResponse<Object>> handleDuplicatePhoneNumber(DuplicatePhoneException exception){
        return ResponseUtil.build(ApiStatus.BAD_REQUEST, exception.getMessage(), null);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleInvalidMethodArgument(MethodArgumentNotValidException exception){
        String errorMessage = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .findFirst()
                .orElse("Validation failed");
        return ResponseUtil.build(ApiStatus.BAD_REQUEST, errorMessage,null);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleAll(Exception exception){
        return ResponseUtil.build(ApiStatus.INTERNAL_ERROR, exception.getMessage(), null);
    }
   }
