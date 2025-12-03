package com.example.schoolmanagementsystem.Advice;

import com.example.schoolmanagementsystem.Api.ApiException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.InvalidDataAccessApiUsageException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.sql.SQLIntegrityConstraintViolationException;

@org.springframework.web.bind.annotation.ControllerAdvice
public class AdviceController {

    @ExceptionHandler(value = ApiException.class)
    public ResponseEntity<?> ApiResponse(ApiException apiException) {
        return ResponseEntity.status(400).body(apiException.getMessage());
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<?> ApiResponse(MethodArgumentNotValidException methodArgumentNotValidException) {
        return ResponseEntity.status(400).body(methodArgumentNotValidException.getMessage());
    }

    @ExceptionHandler(value = MissingPathVariableException.class)
    public ResponseEntity<?> ApiResponse(MissingPathVariableException missingPathVariableException) {
        return ResponseEntity.status(400).body(missingPathVariableException.getMessage());
    }

    @ExceptionHandler(value = ConstraintViolationException.class)
    public ResponseEntity<?> ApiResponse(ConstraintViolationException constraintViolationException) {
        return ResponseEntity.status(400).body(constraintViolationException.getMessage());
    }

    @ExceptionHandler(value = NoResourceFoundException.class)
    public ResponseEntity<?> ApiResponse(NoResourceFoundException noResourceFoundException) {
        return ResponseEntity.status(400).body(noResourceFoundException.getMessage());
    }

    @ExceptionHandler(value = SQLIntegrityConstraintViolationException.class)
    public ResponseEntity<?> ApiResponse(SQLIntegrityConstraintViolationException sqlIntegrityConstraintViolationException) {
        return ResponseEntity.status(400).body(sqlIntegrityConstraintViolationException.getMessage());
    }

    @ExceptionHandler(value = InvalidDataAccessApiUsageException.class)
    public ResponseEntity<?> ApiResponse(InvalidDataAccessApiUsageException invalidDataAccessApiUsageException) {
        return ResponseEntity.status(400).body(invalidDataAccessApiUsageException.getMessage());
    }

    @ExceptionHandler(value = DataIntegrityViolationException.class)
    public ResponseEntity<?> ApiResponse(DataIntegrityViolationException dataIntegrityViolationException) {
        return ResponseEntity.status(400).body(dataIntegrityViolationException.getMessage());
    }

    @ExceptionHandler(value = HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<?> ApiResponse(HttpRequestMethodNotSupportedException httpRequestMethodNotSupportedException) {
        return ResponseEntity.status(400).body(httpRequestMethodNotSupportedException.getMessage());
    }


    @ExceptionHandler(value = HttpMessageNotReadableException.class)
    public ResponseEntity<?> ApiResponse(HttpMessageNotReadableException httpMessageNotReadableException) {
        return ResponseEntity.status(400).body(httpMessageNotReadableException.getMessage());
    }

    @ExceptionHandler(value = MethodArgumentTypeMismatchException.class)
    public ResponseEntity<?> ApiResponse(MethodArgumentTypeMismatchException methodArgumentTypeMismatchException) {
        return ResponseEntity.status(400).body(methodArgumentTypeMismatchException.getMessage());
    }
}
