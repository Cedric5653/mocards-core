package org.burkina.carnet.sante.exception;

import java.util.List;

/**
 * Exception lancée pour les erreurs de validation (400)
 */
public class ValidationException extends RuntimeException {
    private List<String> validationErrors;

    public ValidationException(String message) {
        super(message);
    }

    public ValidationException(String message, List<String> validationErrors) {
        super(message);
        this.validationErrors = validationErrors;
    }

    public List<String> getValidationErrors() { return validationErrors; }
}

