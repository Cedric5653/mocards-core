package org.burkina.carnet.sante.exception;

/**
 * Exception lancée pour les accès interdits (403)
 */
public class ForbiddenException extends RuntimeException {
    public ForbiddenException(String message) {
        super(message);
    }
}

