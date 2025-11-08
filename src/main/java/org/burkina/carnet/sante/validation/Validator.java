package org.burkina.carnet.sante.validation;

/**
 * Interface for entity validators.
 * Validators perform custom business logic validation on entities.
 * 
 * @param <T> the type of entity to validate
 */
public interface Validator<T> {
    
    /**
     * Validates the given entity.
     * 
     * @param entity the entity to validate
     * @param errors the errors collection to add validation errors to
     */
    void validate(T entity, Errors errors);
    
    /**
     * Checks if this validator supports the given class.
     * 
     * @param clazz the class to check
     * @return true if this validator can validate instances of the class
     */
    boolean supports(Class<?> clazz);
}
