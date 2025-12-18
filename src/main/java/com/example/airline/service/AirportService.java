package com.example.airline.service;

import com.example.airline.repository.AirportRepository; 
import com.example.airline.model.Airport;              
import org.springframework.stereotype.Service;  
import java.util.List;

@Service
public class AirportService {

    private final AirportRepository repository;

    public AirportService(AirportRepository repository) {
        this.repository = repository;
    }

    public List<Airport> getAllAirports() {
        return repository.findAll();
    }

    public Airport createAirport(Airport airport) {  
        return repository.save(airport);              
    }

    public void deleteAirport(Long id) {
        repository.deleteById(id);
    }
    
    public Airport getAirportById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Airport not found with id " + id));
    }
    public Airport updateEntity(Long id, Airport entity) {
        Airport existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Airport not found with id " + id));

        // Update each field individually
        existing.setNameAirport(entity.getNameAirport());
        existing.setCountryAirport(entity.getCountryAirport());
        existing.setCityAirport(entity.getCityAirport());

        return repository.save(existing);
    }


}
