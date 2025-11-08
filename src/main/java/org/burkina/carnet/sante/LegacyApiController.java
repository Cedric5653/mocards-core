package org.burkina.carnet.sante;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Contrôleur API REST legacy pour MOCARD (compatibilité OpenMRS)
 */
@RestController
@RequestMapping("/ws/rest/v1")
public class LegacyApiController {

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> apiInfo() {
        Map<String, Object> response = new HashMap<>();
        response.put("name", "MOCARD API");
        response.put("version", "1.0.0-SNAPSHOT");
        response.put("description", "API REST pour le système de santé MOCARD");
        response.put("status", "active");
        
        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("api_info", "/ws/rest/v1/");
        endpoints.put("patients", "/ws/rest/v1/patients");
        endpoints.put("users", "/ws/rest/v1/users");
        endpoints.put("concepts", "/ws/rest/v1/concepts");
        
        response.put("endpoints", endpoints);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/patients")
    public ResponseEntity<Map<String, Object>> getPatients() {
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "patients");
        response.put("count", 0);
        response.put("message", "Endpoint patients - En développement");
        response.put("status", "coming_soon");
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/users")
    public ResponseEntity<Map<String, Object>> getUsers() {
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "users");
        response.put("count", 0);
        response.put("message", "Endpoint users - En développement");
        response.put("status", "coming_soon");
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/concepts")
    public ResponseEntity<Map<String, Object>> getConcepts() {
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "concepts");
        response.put("count", 0);
        response.put("message", "Endpoint concepts - En développement");
        response.put("status", "coming_soon");
        
        return ResponseEntity.ok(response);
    }
}
