
	package com.example.airline.controller;

	import com.example.airline.model.Plane;
	import com.example.airline.service.PlaneService;
	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.*;

	import java.util.List;

		@RestController
		@RequestMapping("/api/Planes")
		public class PlaneController {

		    private final PlaneService planeService;

		    public PlaneController(PlaneService planeService) {
		        this.planeService = planeService;
		    }

		    @GetMapping
		    public List<Plane> getAllPlanes() {
		        return planeService.getAllPlanes();
		    }

		    @GetMapping("/{id}")
		    public ResponseEntity<Plane> getPlaneById(@PathVariable Long id) {
		        return ResponseEntity.ok(planeService.getPlaneById(id));
		    }

		    @PostMapping
		    public ResponseEntity<Plane> createPlane(@RequestBody Plane plane) {
		        Plane createdPlane = planeService.createPlane(plane);
		        return new ResponseEntity<>(createdPlane, HttpStatus.CREATED);
		    }

		    @DeleteMapping("/{id}")
		    public ResponseEntity<Void> deletePlane(@PathVariable Long id) {
		        planeService.deletePlane(id);
		        return ResponseEntity.noContent().build();
		    }
		    @PutMapping("/{id}")
		    public ResponseEntity<Plane> updatePlane(
		            @PathVariable Long id,
		            @RequestBody Plane plane
		    ) {
		        Plane updated = planeService.updatePlane(id, plane); // use the injected service instance
		        return ResponseEntity.ok(updated);
		    }


		}

