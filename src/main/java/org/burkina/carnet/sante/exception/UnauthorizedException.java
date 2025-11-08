package org.burkina.carnet.sante.exception;

/**
 * Exception lancée pour les accès non autorisés (401)
 */
public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}

