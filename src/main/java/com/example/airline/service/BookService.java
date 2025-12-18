package com.example.airline.service;

import com.example.airline.model.*;
import com.example.airline.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final FlightRepository flightRepository;
    private final ClientRepository clientRepository;
    private final UserRepository userRepository;

    public BookService(BookRepository bookRepository, FlightRepository flightRepository,
                       ClientRepository clientRepository, UserRepository userRepository) {
        this.bookRepository = bookRepository;
        this.flightRepository = flightRepository;
        this.clientRepository = clientRepository;
        this.userRepository = userRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id " + id));
    }

    @Transactional
    public Book createBook(String firstName, String lastName, String address,
                           String email, String phone, String passport, LocalDate birthDate,
                           String flightNumber, String typeOfSeat) {

        Flight flight = flightRepository.findByFlightNumber(flightNumber)
                .orElseThrow(() -> new RuntimeException("Flight not found: " + flightNumber));

        if (flight.getNumberOfSeat() <= 0) {
            throw new RuntimeException("No seats available for flight " + flightNumber);
        }

        Optional<Clients> clientOpt = clientRepository.findByNumPassport(passport);
        Clients client;
        if (clientOpt.isPresent()) {
            client = clientOpt.get();
        } else {
            Users user = new Users(firstName, lastName, address, email, phone, birthDate);
            userRepository.save(user);

            client = new Clients(firstName, lastName, address, email, phone, birthDate, passport);
            client.setIdUser(user.getIdUser());
            clientRepository.save(client);
        }
        

        flight.setNumberOfSeat(flight.getNumberOfSeat() - 1);
        flightRepository.save(flight);

        Book book = new Book(flight, client, typeOfSeat);
        return bookRepository.save(book);
        
    }
    public Book createBookingByFlightAndClient(String flightNumber, Long clientId, String typeOfSeat) {
        Flight flight = flightRepository.findByFlightNumber(flightNumber)
                .orElseThrow(() -> new RuntimeException("Flight not found: " + flightNumber));

        Clients client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found with id " + clientId));

        if (flight.getNumberOfSeat() <= 0) {
            throw new RuntimeException("No seats available for flight " + flightNumber);
        }

        flight.setNumberOfSeat(flight.getNumberOfSeat() - 1);
        flightRepository.save(flight);

        Book book = new Book(flight, client, typeOfSeat);
        return bookRepository.save(book);
    }
    public Book updateBook(Long id, String typeOfSeat) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id " + id));
        book.setTypeOfSeat(typeOfSeat);

        return bookRepository.save(book);
    }




    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
    
}
