package com.example.airline.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "clients")
@PrimaryKeyJoinColumn(name = "id_user") // assumes single-table inheritance or joined inheritance
public class Clients extends Users {

    private String numPassport;

    // REQUIRED by JPA
    public Clients() {}

    public Clients(String firstName, String lastName, String address, String email, String phone, LocalDate birthdate, String numPassport) {
        super(firstName, lastName, address, email, phone, birthdate);
        this.numPassport = numPassport;
    }

    public String getNumPassport() {
        return numPassport;
    }

    public void setNumPassport(String numPassport) {
        this.numPassport = numPassport;
    }
}
