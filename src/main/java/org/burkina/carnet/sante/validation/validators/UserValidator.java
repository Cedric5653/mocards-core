package org.burkina.carnet.sante.validation.validators;

import org.burkina.carnet.sante.entity.User;
import org.burkina.carnet.sante.repository.UserRepository;
import org.burkina.carnet.sante.validation.Errors;
import org.burkina.carnet.sante.validation.Validator;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

/**
 * Validator for User entities.
 * Validates business rules for system users.
 */
@Component
public class UserValidator implements Validator<User> {
    
    private final UserRepository userRepository;
    
    public UserValidator(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    @Override
    public void validate(User user, Errors errors) {
        if (user == null) {
            errors.reject("User cannot be null");
            return;
        }
        
        // Validate username
        if (!StringUtils.hasText(user.getUsername())) {
            errors.rejectValue("username", "Username is required");
        } else {
            // Check username length
            if (user.getUsername().length() < 3) {
                errors.rejectValue("username", "Username must be at least 3 characters");
            }
            if (user.getUsername().length() > 50) {
                errors.rejectValue("username", "Username cannot exceed 50 characters");
            }
            
            // Check username uniqueness for new users
            if (user.getUserId() == null) {
                if (userRepository.existsByUsername(user.getUsername())) {
                    errors.rejectValue("username", "Username already exists");
                }
            }
        }
        
        // Validate password for new users
        if (user.getUserId() == null && !StringUtils.hasText(user.getPassword())) {
            errors.rejectValue("password", "Password is required for new users");
        }
        
        // Validate system ID
        if (StringUtils.hasText(user.getSystemId()) && user.getSystemId().length() > 50) {
            errors.rejectValue("systemId", "System ID cannot exceed 50 characters");
        }
        
        // Note: Person association is optional as some users may exist without person records
        
        // Validate retired user
        if (Boolean.TRUE.equals(user.getRetired())) {
            if (!StringUtils.hasText(user.getRetireReason())) {
                errors.rejectValue("retireReason", "Retire reason is required when user is retired");
            }
            if (user.getRetiredBy() == null) {
                errors.rejectValue("retiredBy", "Retired by user is required when user is retired");
            }
        }
    }
    
    @Override
    public boolean supports(Class<?> clazz) {
        return User.class.isAssignableFrom(clazz);
    }
}
