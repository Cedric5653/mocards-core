package org.burkina.carnet.sante.validation.validators;

import org.burkina.carnet.sante.entity.User;
import org.burkina.carnet.sante.repository.UserRepository;
import org.burkina.carnet.sante.validation.Errors;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserValidatorTest {
    
    @Mock
    private UserRepository userRepository;
    
    private UserValidator validator;
    
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        validator = new UserValidator(userRepository);
    }
    
    @Test
    void validate_nullUser_shouldRejectWithGlobalError() {
        Errors errors = new Errors();
        validator.validate(null, errors);
        
        assertTrue(errors.hasErrors());
        assertFalse(errors.getGlobalErrors().isEmpty());
    }
    
    @Test
    void validate_userWithoutUsername_shouldRejectUsername() {
        User user = new User();
        user.setPassword("password123");
        
        Errors errors = new Errors();
        validator.validate(user, errors);
        
        assertTrue(errors.hasErrors());
        assertTrue(errors.getFieldErrors().stream()
            .anyMatch(e -> "username".equals(e.getField())));
    }
    
    @Test
    void validate_usernameTooShort_shouldRejectUsername() {
        User user = new User();
        user.setUsername("ab"); // Less than 3 characters
        user.setPassword("password123");
        
        Errors errors = new Errors();
        validator.validate(user, errors);
        
        assertTrue(errors.hasErrors());
        assertTrue(errors.getFieldErrors().stream()
            .anyMatch(e -> "username".equals(e.getField()) && 
                e.getMessage().contains("at least 3")));
    }
    
    @Test
    void validate_duplicateUsername_shouldRejectUsername() {
        User user = new User();
        user.setUsername("testuser");
        user.setPassword("password123");
        // userId is null, so it's a new user
        
        when(userRepository.existsByUsername("testuser")).thenReturn(true);
        
        Errors errors = new Errors();
        validator.validate(user, errors);
        
        assertTrue(errors.hasErrors());
        assertTrue(errors.getFieldErrors().stream()
            .anyMatch(e -> "username".equals(e.getField()) && 
                e.getMessage().contains("already exists")));
        
        verify(userRepository).existsByUsername("testuser");
    }
    
    @Test
    void validate_newUserWithoutPassword_shouldRejectPassword() {
        User user = new User();
        user.setUsername("testuser");
        // No password set, userId is null (new user)
        
        when(userRepository.existsByUsername("testuser")).thenReturn(false);
        
        Errors errors = new Errors();
        validator.validate(user, errors);
        
        assertTrue(errors.hasErrors());
        assertTrue(errors.getFieldErrors().stream()
            .anyMatch(e -> "password".equals(e.getField())));
    }
    
    @Test
    void validate_validUser_shouldPassWithoutErrors() {
        User user = new User();
        user.setUserId(1); // Existing user
        user.setUsername("testuser");
        user.setPassword("password123");
        
        Errors errors = new Errors();
        validator.validate(user, errors);
        
        assertFalse(errors.hasErrors());
    }
    
    @Test
    void validate_retiredUserWithoutReason_shouldRejectRetireReason() {
        User user = new User();
        user.setUserId(1);
        user.setUsername("testuser");
        user.setRetired(true);
        // Missing retire reason and retired by
        
        Errors errors = new Errors();
        validator.validate(user, errors);
        
        assertTrue(errors.hasErrors());
        assertTrue(errors.getFieldErrors().stream()
            .anyMatch(e -> "retireReason".equals(e.getField())));
        assertTrue(errors.getFieldErrors().stream()
            .anyMatch(e -> "retiredBy".equals(e.getField())));
    }
    
    @Test
    void supports_shouldReturnTrueForUserClass() {
        assertTrue(validator.supports(User.class));
    }
}
