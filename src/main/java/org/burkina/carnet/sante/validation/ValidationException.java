package org.burkina.carnet.sante.validation;

/**
 * Exception thrown when entity validation fails.
 */
public class ValidationException extends RuntimeException {
    
    private final Errors errors;
    
    public ValidationException(Errors errors) {
        super("Validation failed: " + errors.getAllErrorsAsString());
        this.errors = errors;
    }
    
    public ValidationException(String message, Errors errors) {
        super(message);
        this.errors = errors;
    }
    
    public Errors getErrors() {
        return errors;
    }
}
