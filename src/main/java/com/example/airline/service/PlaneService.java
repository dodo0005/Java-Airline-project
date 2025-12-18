package com.example.airline.service;

	import com.example.airline.repository.PlaneRepository; 
	import com.example.airline.model.Plane;              
	import org.springframework.stereotype.Service;  
	import java.util.List;
	@Service
	public class PlaneService {

		    private final PlaneRepository repository;

		    public PlaneService(PlaneRepository repository) {
		        this.repository = repository;
		    }

		    public List<Plane> getAllPlanes() {
		        return repository.findAll();
		    }

		    public Plane createPlane(Plane plane) {  
		        return repository.save(plane);              
		    }

		    public void deletePlane(Long id) {
		        repository.deleteById(id);
		    }
		    
		    public Plane getPlaneById(Long id) {
		        return repository.findById(id)
		                .orElseThrow(() -> new RuntimeException("Plane not found with id " + id));
		    }
		    public Plane updatePlane(Long id, Plane plane) {
		        Plane existing = repository.findById(id)
		                .orElseThrow(() -> new RuntimeException("Plane not found with id " + id));

		        existing.setBrand(plane.getBrand());
		        existing.setModel(plane.getModel());
		        existing.setManufacturingYear(plane.getManufacturingYear());

		        return repository.save(existing);
		    }

		}

