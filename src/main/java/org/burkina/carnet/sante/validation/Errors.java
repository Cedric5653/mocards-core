package org.burkina.carnet.sante.validation;

import java.util.ArrayList;
import java.util.List;

/**
 * Collects validation errors during entity validation.
 */
public class Errors {
    
    private final List<FieldError> fieldErrors = new ArrayList<>();
    private final List<String> globalErrors = new ArrayList<>();
    
    /**
     * Rejects a field with an error.
     * 
     * @param field the field name
     * @param message the error message
     */
    public void rejectValue(String field, String message) {
        fieldErrors.add(new FieldError(field, message));
    }
    
    /**
     * Adds a global error (not tied to a specific field).
     * 
     * @param message the error message
     */
    public void reject(String message) {
        globalErrors.add(message);
    }
    
    /**
     * Checks if there are any errors.
     * 
     * @return true if there are validation errors
     */
    public boolean hasErrors() {
        return !fieldErrors.isEmpty() || !globalErrors.isEmpty();
    }
    
    /**
     * Gets all field errors.
     * 
     * @return list of field errors
     */
    public List<FieldError> getFieldErrors() {
        return new ArrayList<>(fieldErrors);
    }
    
    /**
     * Gets all global errors.
     * 
     * @return list of global error messages
     */
    public List<String> getGlobalErrors() {
        return new ArrayList<>(globalErrors);
    }
    
    /**
     * Gets all errors as a formatted string.
     * 
     * @return formatted error message
     */
    public String getAllErrorsAsString() {
        StringBuilder sb = new StringBuilder();
        for (FieldError fe : fieldErrors) {
            sb.append(fe.getField()).append(": ").append(fe.getMessage()).append("; ");
        }
        for (String ge : globalErrors) {
            sb.append(ge).append("; ");
        }
        return sb.toString();
    }
    
    /**
     * Represents an error on a specific field.
     */
    public static class FieldError {
        private final String field;
        private final String message;
        
        public FieldError(String field, String message) {
            this.field = field;
            this.message = message;
        }
        
        public String getField() {
            return field;
        }
        
        public String getMessage() {
            return message;
        }
    }
}
