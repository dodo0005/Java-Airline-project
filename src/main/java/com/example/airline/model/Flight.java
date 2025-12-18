package com.example.airline.model;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
@Table(name = "flights")
public class Flight {

    @Id
    private String flightNumber;

    private String departureCity;
    private String arrivalCity;
    private LocalTime departureHour;
    private LocalTime arrivalHour;

    @ManyToOne
    @JoinColumn(name = "departure_airport_id", nullable = false)
    private Airport departureAirport;

    @ManyToOne
    @JoinColumn(name = "arrival_airport_id", nullable = false)
    private Airport arrivalAirport;

    @ManyToOne
    @JoinColumn(name = "plane_id", nullable = false)
    private Plane plane;

    private Integer numberOfSeat;
    private Double firstClassSeatPrice;
    private Double premiumSeatPrice;
    private Double businessClassPrice;
    private Double economicsClassPrice;

    // REQUIRED by JPA
    public Flight() {}

    // Full constructor
    public Flight(String flightNumber, String departureCity, String arrivalCity,
                  LocalTime departureHour, LocalTime arrivalHour,
                  Airport departureAirport, Airport arrivalAirport, Plane plane,
                  Integer numberOfSeat, Double firstClassSeatPrice,
                  Double premiumSeatPrice, Double businessClassPrice, Double economicsClassPrice) {
        this.flightNumber = flightNumber;
        this.departureCity = departureCity;
        this.arrivalCity = arrivalCity;
        this.departureHour = departureHour;
        this.arrivalHour = arrivalHour;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.plane = plane;
        this.numberOfSeat = numberOfSeat;
        this.firstClassSeatPrice = firstClassSeatPrice;
        this.premiumSeatPrice = premiumSeatPrice;
        this.businessClassPrice = businessClassPrice;
        this.economicsClassPrice = economicsClassPrice;
    }

    // Getters and Setters
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getDepartureCity() { return departureCity; }
    public void setDepartureCity(String departureCity) { this.departureCity = departureCity; }

    public String getArrivalCity() { return arrivalCity; }
    public void setArrivalCity(String arrivalCity) { this.arrivalCity = arrivalCity; }

    public LocalTime getDepartureHour() { return departureHour; }
    public void setDepartureHour(LocalTime departureHour) { this.departureHour = departureHour; }

    public LocalTime getArrivalHour() { return arrivalHour; }
    public void setArrivalHour(LocalTime arrivalHour) { this.arrivalHour = arrivalHour; }

    public Airport getDepartureAirport() { return departureAirport; }
    public void setDepartureAirport(Airport departureAirport) { this.departureAirport = departureAirport; }

    public Airport getArrivalAirport() { return arrivalAirport; }
    public void setArrivalAirport(Airport arrivalAirport) { this.arrivalAirport = arrivalAirport; }

    public Plane getPlane() { return plane; }
    public void setPlane(Plane plane) { this.plane = plane; }

    public Integer getNumberOfSeat() { return numberOfSeat; }
    public void setNumberOfSeat(Integer numberOfSeat) { this.numberOfSeat = numberOfSeat; }

    public Double getFirstClassSeatPrice() { return firstClassSeatPrice; }
    public void setFirstClassSeatPrice(Double firstClassSeatPrice) { this.firstClassSeatPrice = firstClassSeatPrice; }

    public Double getPremiumSeatPrice() { return premiumSeatPrice; }
    public void setPremiumSeatPrice(Double premiumSeatPrice) { this.premiumSeatPrice = premiumSeatPrice; }

    public Double getBusinessClassPrice() { return businessClassPrice; }
    public void setBusinessClassPrice(Double businessClassPrice) { this.businessClassPrice = businessClassPrice; }

    public Double getEconomicsClassPrice() { return economicsClassPrice; }
    public void setEconomicsClassPrice(Double economicsClassPrice) { this.economicsClassPrice = economicsClassPrice; }
}
