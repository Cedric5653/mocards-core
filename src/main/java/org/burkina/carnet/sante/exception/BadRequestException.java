package org.burkina.carnet.sante.exception;

/**
 * Exception lancée pour les requêtes invalides (400)
 */
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}

