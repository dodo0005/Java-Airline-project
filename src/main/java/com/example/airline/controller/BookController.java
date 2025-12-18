package com.example.airline.controller;

import com.example.airline.dto.BookingRequest;
import com.example.airline.model.Book;
import com.example.airline.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @PostMapping("/book")
    public ResponseEntity<Book> createBooking(@RequestBody BookingRequest request) {
        Book createdBook = bookService.createBook(
            request.firstName,
            request.lastName,
            request.address,
            request.email,
            request.phone,
            request.passport,
            request.birthDate,
            request.flightNumber,
            request.typeOfSeat
        );
        return new ResponseEntity<>(createdBook, HttpStatus.CREATED);
    }
    @PostMapping
    public ResponseEntity<Book> createBooking(
            @RequestParam String flightNumber,
            @RequestParam Long clientId,
            @RequestParam String seatType
    ) {
        Book book = bookService.createBookingByFlightAndClient(flightNumber, clientId, seatType);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable Long id,
            @RequestBody Book book
    ) {
        Book updated = bookService.updateBook(id, book.getTypeOfSeat()); // only typeOfSeat is updatable
        return ResponseEntity.ok(updated);
    }




}
