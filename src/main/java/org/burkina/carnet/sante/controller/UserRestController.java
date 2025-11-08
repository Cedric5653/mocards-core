package org.burkina.carnet.sante.controller;

import jakarta.validation.Valid;
import org.burkina.carnet.sante.dto.UserCreateDTO;
import org.burkina.carnet.sante.entity.User;
import org.burkina.carnet.sante.exception.ResourceNotFoundException;
import org.burkina.carnet.sante.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller REST pour la gestion des utilisateurs
 */
@RestController
@RequestMapping("/api/users")
public class UserRestController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy) {
        
        Pageable pageable = sortBy != null ? 
            PageRequest.of(page, size, Sort.by(sortBy)) : 
            PageRequest.of(page, size);
        
        Page<User> userPage = userService.findAll(pageable);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "users");
        response.put("page", userPage.getNumber());
        response.put("size", userPage.getSize());
        response.put("totalElements", userPage.getTotalElements());
        response.put("totalPages", userPage.getTotalPages());
        response.put("results", userPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{username}")
    public ResponseEntity<Map<String, Object>> getUserByUsername(@PathVariable String username) {
        User user = userService.findByUsername(username)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + username));
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "user");
        response.put("username", username);
        response.put("user", user);
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createUser(@Valid @RequestBody UserCreateDTO dto) {
        User user = userService.createUser(
            dto.getUsername(),
            dto.getPassword(),
            dto.getSystemId() != null ? dto.getSystemId() : dto.getUsername(),
            dto.getPersonId()
        );
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "user");
        response.put("message", "Utilisateur créé avec succès");
        response.put("user", user);
        
        return ResponseEntity.ok(response);
    }
}

