package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Location;
import org.burkina.carnet.sante.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LocationService {
    
    @Autowired
    private LocationRepository locationRepository;
    
    public Location createLocation(String name, String description) {
        Location location = new Location();
        location.setName(name);
        location.setDescription(description);
        location.setCreator(1);
        
        return locationRepository.save(location);
    }
    
    public Optional<Location> findByUuid(String uuid) {
        return locationRepository.findByUuid(uuid);
    }
    
    public Optional<Location> findByName(String name) {
        return locationRepository.findByName(name);
    }
    
    public List<Location> findActiveLocations() {
        return locationRepository.findByRetiredFalse();
    }
    
    public List<Location> findAll() {
        return locationRepository.findAll();
    }
    
    public Optional<Location> findById(Integer locationId) {
        return locationRepository.findById(locationId);
    }
    
    public Location save(Location location) {
        return locationRepository.save(location);
    }
}

