package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.validation.Errors;
import org.burkina.carnet.sante.validation.ValidationException;
import org.burkina.carnet.sante.validation.Validator;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for running validators on entities.
 */
@Service
public class ValidatorService {
    
    private final List<Validator<?>> validators;
    
    public ValidatorService(List<Validator<?>> validators) {
        this.validators = validators;
    }
    
    /**
     * Validates an entity using all applicable validators.
     * 
     * @param entity the entity to validate
     * @throws ValidationException if validation fails
     */
    public void validate(Object entity) throws ValidationException {
        Errors errors = new Errors();
        
        for (Validator validator : validators) {
            if (validator.supports(entity.getClass())) {
                validator.validate(entity, errors);
            }
        }
        
        if (errors.hasErrors()) {
            throw new ValidationException(errors);
        }
    }
    
    /**
     * Validates an entity and returns errors without throwing an exception.
     * 
     * @param entity the entity to validate
     * @return the errors collection
     */
    public Errors validateAndReturnErrors(Object entity) {
        Errors errors = new Errors();
        
        for (Validator validator : validators) {
            if (validator.supports(entity.getClass())) {
                validator.validate(entity, errors);
            }
        }
        
        return errors;
    }
}
