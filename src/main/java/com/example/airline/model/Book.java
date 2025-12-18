package com.example.airline.model;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReservation;

    @ManyToOne
    @JoinColumn(name = "flight_number", nullable = false)
    private Flight flight;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Clients client;

    private String typeOfSeat;

    // REQUIRED by JPA
    public Book() {}

    public Book(Flight flight, Clients client, String typeOfSeat) {
        this.flight = flight;
        this.client = client;
        this.typeOfSeat = typeOfSeat;
    }

    // Getters & Setters
    public Long getIdReservation() {
        return idReservation;
    }

    public void setIdReservation(Long idReservation) {
        this.idReservation = idReservation;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public Clients getClient() {
        return client;
    }

    public void setClient(Clients client) {
        this.client = client;
    }

    public String getTypeOfSeat() {
        return typeOfSeat;
    }

    public void setTypeOfSeat(String typeOfSeat) {
        this.typeOfSeat = typeOfSeat;
    }
}
