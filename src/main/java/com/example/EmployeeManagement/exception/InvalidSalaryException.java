package com.example.EmployeeManagement.exception;

public class InvalidSalaryException extends RuntimeException{
    public InvalidSalaryException(String message) {
        super(message);
    }
}
