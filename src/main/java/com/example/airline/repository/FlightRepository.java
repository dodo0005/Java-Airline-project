package com.example.airline.repository;

import com.example.airline.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.time.LocalTime;
import java.util.List;
@Repository
public interface FlightRepository extends JpaRepository<Flight, String> {
    Optional<Flight> findByFlightNumber(String flightNumber);
    void deleteByFlightNumber(String flightNumber);
    List<Flight> findByDepartureCityAndArrivalCityAndDepartureHour(
            String departureCity,
            String arrivalCity,
            LocalTime departureHour
    );
}
