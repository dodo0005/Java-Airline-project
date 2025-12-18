package com.example.airline;

import com.example.airline.model.*;
import com.example.airline.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ClientRepository clientRepository;
    private final EmployeeRepository employeeRepository;
    private final PlaneRepository planeRepository;
    private final AirportRepository airportRepository;
    private final FlightRepository flightRepository;
    private final BookRepository bookRepository;
    private final MilesRewardRepository milesRewardRepository;

    public DataInitializer(
            UserRepository userRepository,
            ClientRepository clientRepository,
            EmployeeRepository employeeRepository,
            PlaneRepository planeRepository,
            AirportRepository airportRepository,
            FlightRepository flightRepository,
            BookRepository bookRepository,
            MilesRewardRepository milesRewardRepository
    ) {
        this.userRepository = userRepository;
        this.clientRepository = clientRepository;
        this.employeeRepository = employeeRepository;
        this.planeRepository = planeRepository;
        this.airportRepository = airportRepository;
        this.flightRepository = flightRepository;
        this.bookRepository = bookRepository;
        this.milesRewardRepository = milesRewardRepository;
    }

    @Override
    public void run(String... args) {

        /* ---------- CLIENT ---------- */
        Clients client = new Clients(
                "John",
                "Doe",
                "123 Street",
                "john@example.com",
                "123456789",
                LocalDate.of(1990, 1, 1),
                "P1234567"
        );
        clientRepository.save(client);
        Clients client2 = new Clients(
                "Alice", "Brown", "789 Road", "alice@example.com", "555111222",
                LocalDate.of(1995, 3, 15), "P7654321"
        );
        clientRepository.save(client2);
        /* ---------- EMPLOYEE ---------- */
        Employees employee = new Employees(
                "Jane",
                "Smith",
                "456 Avenue",
                "jane@example.com",
                "987654321",
                LocalDate.of(1985, 5, 10),
                101,
                "Pilot",
                "Captain"
        );
        employeeRepository.save(employee);
        Employees emp2 = new Employees(
                "Mark", "Taylor", "321 Blvd", "mark@example.com", "444333222",
                LocalDate.of(1980, 7, 20), 102, "Co-Pilot", "First Officer"
        );
        employeeRepository.save(emp2);
        /* ---------- PLANE ---------- */
        Plane plane1 = new Plane("Boeing", "737", 2018);
        Plane plane2 = new Plane("Airbus", "A320", 2020);
        
        planeRepository.save(plane1);
        planeRepository.save(plane2);

        /* ---------- AIRPORTS ---------- */
        Airport airport1 = new Airport("JFK", "USA", "New York");
        Airport airport2 = new Airport("LHR", "UK", "London");
        Airport airport3= new Airport("CDG", "France", "Paris");
        airportRepository.save(airport1);
        airportRepository.save(airport2);
        airportRepository.save(airport3);

        /* ---------- FLIGHT ---------- */
        Flight flight1 = new Flight(
        	    "FL123",
        	    "New York",
        	    "London",
        	    LocalTime.of(10,0),
        	    LocalTime.of(20,0),
        	    airport1,
        	    airport2,
        	    plane1,
        	    200,
        	    500.0, 400.0, 300.0, 200.0
        	);

        flightRepository.save(flight1);
        Flight flight2 = new Flight(
                "FL456", "London", "Paris",
                LocalTime.of(9,0), LocalTime.of(11,0),
                airport1, airport3, plane2,
                180, 450.0, 350.0, 250.0, 150.0
        );
        flightRepository.save(flight2);

        /* ---------- BOOKING ---------- */
        Book booking1 = new Book(flight1, client, "Business");
        Book booking2 = new Book(flight1, client, "Economy");
        Book booking3 = new Book(flight1, client, "First Class");
        bookRepository.save(booking1);
        bookRepository.save(booking2);
        bookRepository.save(booking3);
        Book booking4 = new Book(flight2, client2, "Economy");
        Book booking5 = new Book(flight2, client2, "Business");
        Book booking6 = new Book(flight2, client2, "First Class");
        bookRepository.save(booking4);
        bookRepository.save(booking5);
        bookRepository.save(booking6);

        /* ---------- MILES REWARD ---------- */
        MilesReward reward1 = new MilesReward(client, flight1, LocalDate.now());
        MilesReward reward2 = new MilesReward(client2, flight2, LocalDate.now().minusDays(1));
        milesRewardRepository.save(reward1);
        milesRewardRepository.save(reward2);

        System.out.println("✅ Sample data inserted successfully!");
    }
}
