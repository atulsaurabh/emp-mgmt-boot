package tech.creative.employee.exception;

public class EmployeeNotExistsException extends RuntimeException{
    public EmployeeNotExistsException(String message) {
        super(message);
    }
}
