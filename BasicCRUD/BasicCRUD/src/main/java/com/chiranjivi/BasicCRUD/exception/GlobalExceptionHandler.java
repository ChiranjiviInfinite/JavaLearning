package com.chiranjivi.BasicCRUD.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Handle Employee Not Found
    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<Object> handleEmployeeNotFound(EmployeeNotFoundException ex) {
        return buildResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    // Handle Duplicate Employee
    @ExceptionHandler(DuplicateEmployeeException.class)
    public ResponseEntity<Object> handleDuplicateEmployee(DuplicateEmployeeException ex) {
        return buildResponse(ex.getMessage(), HttpStatus.CONFLICT);
    }

    // Invalid ID
    @ExceptionHandler(InvalidEmployeeIdException.class)
    public ResponseEntity<Object> handleInvalidId(InvalidEmployeeIdException ex) {
        return buildResponse(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    // Invalid Salary
    @ExceptionHandler(InvalidSalaryException.class)
    public ResponseEntity<Object> handleInvalidSalary(InvalidSalaryException ex) {
        return buildResponse(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    // Handle all remaining exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneralException(Exception ex) {
        return buildResponse("Something went wrong: " + ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Helper method to build JSON response
    private ResponseEntity<Object> buildResponse(String message, HttpStatus status) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", message);

        return new ResponseEntity<>(body, status);
    }
}

