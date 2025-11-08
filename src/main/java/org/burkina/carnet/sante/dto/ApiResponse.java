package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Réponse API standard
 */
public class ApiResponse {
    
    private String resource;
    private String path;
    private LocalDateTime timestamp = LocalDateTime.now();
    private Map<String, Object> data = new HashMap<>();
    
    public ApiResponse() {}
    
    public ApiResponse(String resource, String path) {
        this.resource = resource;
        this.path = path;
    }
    
    public static ApiResponse success(String resource, String path) {
        return new ApiResponse(resource, path);
    }
    
    public static ApiResponse error(String resource, String path, String message) {
        ApiResponse response = new ApiResponse(resource, path);
        response.addData("error", message);
        return response;
    }
    
    public ApiResponse addData(String key, Object value) {
        this.data.put(key, value);
        return this;
    }
    
    // Getters and Setters
    public String getResource() { return resource; }
    public void setResource(String resource) { this.resource = resource; }
    
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
    
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    
    public Map<String, Object> getData() { return data; }
    public void setData(Map<String, Object> data) { this.data = data; }
}

