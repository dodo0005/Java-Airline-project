
	package com.example.airline.controller;

	import com.example.airline.model.Flight;
	import com.example.airline.service.FlightService;
	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.*;
	import java.time.LocalTime;


	import java.util.List;

		@RestController
		@RequestMapping("/api/Flights")
		public class FlightController {

		    private final FlightService flightService;

		    public FlightController(FlightService flightService) {
		        this.flightService = flightService;
		    }

		    @GetMapping
		    public List<Flight> getAllFlights() {
		        return flightService.getAllFlights();
		    }

		    @GetMapping("/{flightNumber}")
		    public ResponseEntity<Flight> getFlightByFlightNumber(@PathVariable String flightNumber) {
		        return ResponseEntity.ok(flightService.getFlightByFlightNumber(flightNumber));
		    }


		    @PostMapping
		    public ResponseEntity<Flight> createFlight(@RequestBody Flight flight) {
		        Flight createdFlight = flightService.createFlight(flight);
		        return new ResponseEntity<>(createdFlight, HttpStatus.CREATED);
		    }

		    @DeleteMapping("/{flightNumber}")
		    public ResponseEntity<Void> deleteFlight(@PathVariable String flightNumber) {
		        flightService.deleteFlight(flightNumber);
		        return ResponseEntity.noContent().build();
		    }
		
		
		@GetMapping("/search")
		public ResponseEntity<List<Flight>> searchFlights(
		        @RequestParam String departureCity,
		        @RequestParam String arrivalCity,
		        @RequestParam LocalTime departureHour
		) {
		    return ResponseEntity.ok(
		            flightService.searchFlights(departureCity, arrivalCity, departureHour)
		    );
		}
		@PutMapping("/{flightNumber}")
		public ResponseEntity<Flight> updateFlight(
		        @PathVariable String flightNumber,
		        @RequestBody Flight flight
		) {
		    Flight updatedFlight = flightService.updateFlight(flightNumber, flight);
		    return ResponseEntity.ok(updatedFlight);
		}


		}
