package com.example.airline.service;

import com.example.airline.repository.FlightRepository; 
import org.springframework.transaction.annotation.Transactional;

import com.example.airline.model.Flight;              
import org.springframework.stereotype.Service;  
import java.util.List;
import java.time.LocalTime;

@Service
public class FlightService {

		    private final FlightRepository repository;

		    public FlightService(FlightRepository repository) {
		        this.repository = repository;
		    }

		    public List<Flight> getAllFlights() {
		        return repository.findAll();
		    }

		    public Flight createFlight(Flight flight) {  
		        return repository.save(flight);              
		    }
@Transactional
		    public void deleteFlight(String flightNumber) {
		        Flight flight = repository.findByFlightNumber(flightNumber)
		                .orElseThrow(() -> new RuntimeException("Flight not found: " + flightNumber));
		        repository.delete(flight);
		    }
		    
		    public Flight getFlightByFlightNumber(String flightNumber) {
		        return repository.findByFlightNumber(flightNumber)
		                .orElseThrow(() -> new RuntimeException("Flight not found with id " + flightNumber));
		    }
		    public List<Flight> searchFlights(
		            String departureCity,
		            String arrivalCity,
		            LocalTime departureHour
		    ) {
		        return repository.findByDepartureCityAndArrivalCityAndDepartureHour(
		                departureCity, arrivalCity, departureHour
		        );
		    }
		    public Flight updateFlight(String flightNumber, Flight flight) {
		        Flight existing = repository.findByFlightNumber(flightNumber)
		                .orElseThrow(() -> new RuntimeException("Flight not found with flightNumber " + flightNumber));

		        existing.setDepartureCity(flight.getDepartureCity());
		        existing.setArrivalCity(flight.getArrivalCity());
		        existing.setDepartureHour(flight.getDepartureHour());
		        existing.setArrivalHour(flight.getArrivalHour());
		        existing.setDepartureAirport(flight.getDepartureAirport());
		        existing.setArrivalAirport(flight.getArrivalAirport());
		        existing.setPlane(flight.getPlane());
		        existing.setNumberOfSeat(flight.getNumberOfSeat());
		        existing.setFirstClassSeatPrice(flight.getFirstClassSeatPrice());
		        existing.setPremiumSeatPrice(flight.getPremiumSeatPrice());
		        existing.setBusinessClassPrice(flight.getBusinessClassPrice());
		        existing.setEconomicsClassPrice(flight.getEconomicsClassPrice());

		        return repository.save(existing);
		    }

		}


