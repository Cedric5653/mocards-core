package org.burkina.carnet.sante.controller;

import jakarta.validation.Valid;
import org.burkina.carnet.sante.dto.ApiResponse;
import org.burkina.carnet.sante.entity.Location;
import org.burkina.carnet.sante.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/locations")
public class LocationController {
    
    @Autowired
    private LocationService locationService;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllLocations() {
        List<Location> locations = locationService.findAll();
        
        ApiResponse response = ApiResponse.success("locations", "/api/locations");
        response.addData("count", locations.size());
        response.addData("results", locations);
        
        return ResponseEntity.ok(convertToMap(response));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getLocationById(@PathVariable Integer id) {
        return locationService.findById(id)
            .map(location -> {
                ApiResponse response = ApiResponse.success("location", "/api/locations/" + id);
                response.addData("location", location);
                return ResponseEntity.ok(convertToMap(response));
            })
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/active")
    public ResponseEntity<Map<String, Object>> getActiveLocations() {
        List<Location> locations = locationService.findActiveLocations();
        
        ApiResponse response = ApiResponse.success("locations", "/api/locations/active");
        response.addData("count", locations.size());
        response.addData("results", locations);
        
        return ResponseEntity.ok(convertToMap(response));
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createLocation(@Valid @RequestBody org.burkina.carnet.sante.dto.LocationCreateDTO dto) {
        Location location = locationService.createLocation(dto.getName(), dto.getDescription());
        
        ApiResponse response = ApiResponse.success("location", "/api/locations");
        response.addData("message", "Location créée avec succès");
        response.addData("location", location);
        
        return ResponseEntity.ok(convertToMap(response));
    }
    
    private Map<String, Object> convertToMap(ApiResponse response) {
        Map<String, Object> map = new HashMap<>();
        map.put("resource", response.getResource());
        map.put("path", response.getPath());
        map.put("timestamp", response.getTimestamp());
        map.putAll(response.getData());
        return map;
    }
}

